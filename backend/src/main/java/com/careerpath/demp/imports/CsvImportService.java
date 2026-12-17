package com.careerpath.demp.imports;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import com.careerpath.demp.domain.entities.AdmissionRequirementEntity;
import com.careerpath.demp.domain.entities.ApplicationPeriodEntity;
import com.careerpath.demp.domain.entities.BursaryCategoryEntity;
import com.careerpath.demp.domain.entities.BursaryEntity;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.domain.entities.CareerFieldEntity;
import com.careerpath.demp.domain.entities.CareerSubjectEntity;
import com.careerpath.demp.domain.entities.GuidancePageEntity;
import com.careerpath.demp.domain.entities.InstitutionEntity;
import com.careerpath.demp.domain.entities.LabourIndicatorEntity;
import com.careerpath.demp.domain.entities.QualificationEntity;
import com.careerpath.demp.domain.entities.SubjectEntity;
import com.careerpath.demp.imports.ImportReport.FileResult;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

/**
 * Imports the ten CSV files in an order that respects the foreign keys.
 *
 * - Every row is saved in its own transaction, so one bad row never stops the
 * import.
 * - A file is skipped when its table already contains data, so running twice is
 * safe.
 * - Relationships are set with em.getReference(...), because several of your
 * entities use
 * cascade = ALL on @ManyToOne, which would reject an entity that is no longer
 * managed.
 */
@Service
public class CsvImportService {

    private static final Logger log = LoggerFactory.getLogger(CsvImportService.class);

    @PersistenceContext
    private EntityManager em;

    private final TransactionTemplate tx;

    public CsvImportService(PlatformTransactionManager transactionManager) {
        this.tx = new TransactionTemplate(transactionManager);
    }

    public ImportReport run(Path dir) {
        ImportReport report = new ImportReport();

        // 1. Institutions (other files point at them)
        Map<String, Long> institutionIdsByCsvId = new HashMap<>();
        report.add(importFile(dir, Spec.of("institutions.csv", InstitutionEntity.class)
                .after((entity, row, result) -> institutionIdsByCsvId.put(row.get("id"), entity.getId()))));
        // Also by name, so later files still resolve when institutions were imported in
        // an earlier run
        Map<String, Long> institutionIdsByName = loadIdsByName(InstitutionEntity.class, "institutionName");

        // 2. Subjects and qualifications
        report.add(importFile(dir, Spec.of("subjects.csv", SubjectEntity.class)));
        report.add(importFile(dir, Spec.of("qualifications.csv", QualificationEntity.class)
                .rename("qualification_id", "saqa_qualification_id")));

        // 3. Careers. Career fields are shared records: created once, reused by every
        // career
        Map<String, Long> careerFieldIds = loadIdsByName(CareerFieldEntity.class, "name");
        Map<String, Long> subjectIds = loadIdsByName(SubjectEntity.class, "subjectName");

        report.add(importFile(dir, Spec.of("careers.csv", CareerEntity.class)
                .handled("career_field", "suggested_school_subjects")
                .prepare(rows -> ensureReferences(CareerFieldEntity.class, "name",
                        columnValues(rows, "career_field"), careerFieldIds))
                .before((career, row, result) -> {
                    String field = row.get("career_field");
                    if (field != null) {
                        career.setCareerField(
                                em.getReference(CareerFieldEntity.class, careerFieldIds.get(norm(field))));
                    }
                    career.setSuggestedSchoolSubjects(row.get("suggested_school_subjects"));
                })
                .after((career, row, result) -> {
                    String list = row.get("suggested_school_subjects");
                    if (list == null)
                        return;
                    Set<Long> linked = new HashSet<>();
                    for (String part : list.split("(?i);|\\s+or\\s+")) {
                        String name = norm(part.trim());
                        if (name.isEmpty())
                            continue;
                        List<Long> ids = new ArrayList<>();
                        if (subjectIds.containsKey(name)) {
                            ids.add(subjectIds.get(name));
                        } else {
                            subjectIds.forEach((k, v) -> {
                                if (k.startsWith(name))
                                    ids.add(v);
                            });
                        }
                        for (Long id : ids) {
                            if (!linked.add(id))
                                continue;
                            CareerSubjectEntity link = new CareerSubjectEntity();
                            link.setCareer(career);
                            link.setSubject(em.getReference(SubjectEntity.class, id));
                            em.persist(link);
                        }
                    }
                })));

        // 4. Files that belong to an institution
        report.add(importFile(
                dir,
                Spec.of("admission_requirements.csv", AdmissionRequirementEntity.class)

                        .handled("institution_id", "institution_name")

                        .before((entity, row, result) -> {

                            Long institutionId = findInstitutionId(
                                    row,
                                    institutionIdsByCsvId,
                                    institutionIdsByName);

                            if (institutionId != null) {

                                entity.setInstitution(
                                        em.getReference(
                                                InstitutionEntity.class,
                                                institutionId));

                            } else {

                                // Preserve generic sources such as Khetha and DHET.
                                entity.setSourceName(row.get("institution_name"));
                            }
                        })));

        // The CSV column is date_type, your entity field is dataType
        String dateTypeField = RowPopulator.hasWritableProperty(ApplicationPeriodEntity.class, "dateType")
                ? "date_type"
                : "data_type";
        report.add(importFile(dir, Spec.of("application_periods.csv", ApplicationPeriodEntity.class)
                .handled("institution_id", "institution_name")
                .rename("date_type", dateTypeField)
                .before((entity, row, result) -> entity.setInstitution(
                        em.getReference(InstitutionEntity.class,
                                resolveInstitutionId(row, institutionIdsByCsvId, institutionIdsByName))))));

        // 5. Bursaries. Categories are shared records too
        Map<String, Long> categoryIds = loadIdsByName(BursaryCategoryEntity.class, "categoryName");

        report.add(importFile(dir, Spec.of("bursary_index.csv", BursaryListingEntity.class)
                .handled("category", "bursary_category")
                .prepare(rows -> ensureReferences(BursaryCategoryEntity.class, "categoryName",
                        categoryNames(rows), categoryIds))
                .before((entity, row, result) -> {
                    String category = categoryName(row);
                    if (category != null) {
                        entity.setBursaryCategory(
                                em.getReference(BursaryCategoryEntity.class, categoryIds.get(norm(category))));
                    }
                })));

        report.add(importFile(dir, Spec.of("bursaries.csv", BursaryEntity.class)
                .handled("category", "bursary_category")
                .prepare(rows -> ensureReferences(BursaryCategoryEntity.class, "categoryName",
                        categoryNames(rows), categoryIds))
                .before((entity, row, result) -> {
                    String category = categoryName(row);
                    if (category != null) {
                        entity.setBursaryCategory(
                                em.getReference(BursaryCategoryEntity.class, categoryIds.get(norm(category))));
                    }
                })));

        // 6. Stand-alone files
        report.add(importFile(dir, Spec.of("guidance_pages.csv", GuidancePageEntity.class)));
        report.add(importFile(dir, Spec.of("labour_indicators.csv", LabourIndicatorEntity.class)));

        return report;
    }

    private Long findInstitutionId(
            CsvRow row,
            Map<String, Long> byCsvId,
            Map<String, Long> byName) {

        Long id = byCsvId.get(row.get("institution_id"));

        if (id == null && row.get("institution_name") != null) {

            id = byName.get(
                    norm(row.get("institution_name")));
        }

        return id;
    }
    // The generic import of one file

    private <E> FileResult importFile(Path dir, Spec<E> spec) {
        FileResult result = new FileResult(spec.fileName);
        Path file = dir.resolve(spec.fileName);

        if (!Files.isRegularFile(file)) {
            result.skip("file not found: " + file.toAbsolutePath());
            return result;
        }
        if (count(spec.type) > 0) {
            result.skip("the table already contains data, nothing imported");
            return result;
        }

        List<CsvRow> rows;
        try {
            rows = CsvFileReader.read(file);
        } catch (Exception e) {
            result.skip("could not read the file: " + e.getMessage());
            return result;
        }
        result.setRowsRead(rows.size());

        try {
            spec.prepare.accept(rows);
        } catch (Exception e) {
            result.skip("preparation failed: " + rootMessage(e));
            return result;
        }

        Set<String> unmappedColumns = new TreeSet<>();
        for (CsvRow row : rows) {
            try {
                tx.executeWithoutResult(status -> {
                    E entity = BeanUtils.instantiateClass(spec.type);
                    RowPopulator.populate(entity, row, spec.handled, spec.renames, unmappedColumns, result);
                    spec.before.apply(entity, row, result);
                    em.persist(entity);
                    spec.after.apply(entity, row, result);
                });
                result.addInserted();
            } catch (Exception e) {
                result.fail(row.number(), rootMessage(e));
            }
        }
        result.setUnmappedColumns(unmappedColumns);
        log.info("{}: {} of {} rows imported", spec.fileName, result.getInserted(), result.getRowsRead());
        return result;
    }

    // Helpers

    private long count(Class<?> type) {
        CriteriaBuilder builder = em.getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);
        query.select(builder.count(query.from(type)));
        return em.createQuery(query).getSingleResult();
    }

    // Ids of the rows already in a table, keyed by a name property (lower case)
    private <E> Map<String, Long> loadIdsByName(Class<E> type, String nameProperty) {
        CriteriaQuery<E> query = em.getCriteriaBuilder().createQuery(type);
        query.select(query.from(type));
        Map<String, Long> ids = new HashMap<>();
        for (E entity : em.createQuery(query).getResultList()) {
            Object name = RowPopulator.get(entity, nameProperty);
            if (name != null) {
                ids.putIfAbsent(norm(name.toString()), (Long) RowPopulator.get(entity, "id"));
            }
        }
        return ids;
    }

    // Saves reference rows (career fields, bursary categories) that do not exist
    // yet
    private <E> void ensureReferences(Class<E> type, String nameProperty, Collection<String> names,
            Map<String, Long> existingIds) {
        for (String name : new TreeSet<>(names)) {
            if (existingIds.containsKey(norm(name))) {
                continue;
            }
            tx.executeWithoutResult(status -> {
                E entity = BeanUtils.instantiateClass(type);
                RowPopulator.set(entity, nameProperty, name);
                em.persist(entity);
                existingIds.put(norm(name), (Long) RowPopulator.get(entity, "id"));
            });
        }
    }

    private Long resolveInstitutionId(CsvRow row, Map<String, Long> byCsvId, Map<String, Long> byName) {
        Long id = byCsvId.get(row.get("institution_id"));
        if (id == null && row.get("institution_name") != null) {
            id = byName.get(norm(row.get("institution_name")));
        }
        if (id == null) {
            throw new IllegalStateException("institution not found (institution_id="
                    + row.get("institution_id") + ", institution_name=" + row.get("institution_name") + ")");
        }
        return id;
    }

    private static String missingProperty(Class<?> type, String property) {
        return RowPopulator.hasWritableProperty(type, property) ? null
                : type.getSimpleName() + " has no '" + property
                        + "' field. Add it (see ENTITY_EDITS.md), then run the import again.";
    }

    private static List<String> columnValues(List<CsvRow> rows, String column) {
        return rows.stream().map(row -> row.get(column)).filter(Objects::nonNull).toList();
    }

    private static String categoryName(CsvRow row) {
        return row.get("category") != null ? row.get("category") : row.get("bursary_category");
    }

    private static List<String> categoryNames(List<CsvRow> rows) {
        return rows.stream().map(CsvImportService::categoryName).filter(Objects::nonNull).toList();
    }

    private static String norm(String text) {
        return text.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    private static String rootMessage(Throwable error) {
        Throwable root = error;
        while (root.getCause() != null && root.getCause() != root) {
            root = root.getCause();
        }
        String message = root.getMessage() == null ? root.getClass().getSimpleName() : root.getMessage();
        return message.length() > 300 ? message.substring(0, 300) + "..." : message;
    }

    // Description of one import: file, entity and the small differences

    @FunctionalInterface
    private interface RowHook<E> {
        void apply(E entity, CsvRow row, FileResult result);
    }

    private static final class Spec<E> {
        final String fileName;
        final Class<E> type;
        final Set<String> handled = new HashSet<>();
        final Map<String, String> renames = new HashMap<>();
        Consumer<List<CsvRow>> prepare = rows -> {
        };
        RowHook<E> before = (entity, row, result) -> {
        };
        RowHook<E> after = (entity, row, result) -> {
        };

        private Spec(String fileName, Class<E> type) {
            this.fileName = fileName;
            this.type = type;
        }

        static <E> Spec<E> of(String fileName, Class<E> type) {
            return new Spec<>(fileName, type);
        }

        // Columns the importer handles itself, so they are not copied automatically
        Spec<E> handled(String... columns) {
            handled.addAll(List.of(columns));
            return this;
        }

        // Store a column in a field with another name
        Spec<E> rename(String column, String newName) {
            renames.put(column, newName);
            return this;
        }

        // Runs once, after the file is read and before the first row is saved
        Spec<E> prepare(Consumer<List<CsvRow>> action) {
            this.prepare = action;
            return this;
        }

        // Runs for each row before it is saved (set relationships here)
        Spec<E> before(RowHook<E> hook) {
            this.before = hook;
            return this;
        }

        // Runs for each row after it is saved
        Spec<E> after(RowHook<E> hook) {
            this.after = hook;
            return this;
        }
    }
}
