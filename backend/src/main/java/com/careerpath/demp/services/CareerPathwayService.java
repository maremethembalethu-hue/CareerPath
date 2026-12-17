package com.careerpath.demp.services;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.careerpath.demp.domain.dto.CareerPathwayDto;
import com.careerpath.demp.domain.dto.CareerPathwayDto.BursaryItem;
import com.careerpath.demp.domain.dto.CareerPathwayDto.SubjectItem;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.repositories.BursaryListingRepository;
import com.careerpath.demp.repositories.CareerRepository;
import com.careerpath.demp.repositories.CareerSubjectRepository;

import jakarta.persistence.EntityNotFoundException;

/**
 * Joins a career with its suggested school subjects and the bursaries for its
 * field.
 */
@Service
public class CareerPathwayService {

        private static final int MAX_BURSARIES = 12;

        // Career field name -> bursary category names (as in bursary_index.csv).
        // Fields without an entry have no matching category yet.
        private static final Map<String, List<String>> FIELD_TO_CATEGORIES = Map.ofEntries(
                        Map.entry("Engineering", List.of("Engineering")),
                        Map.entry("Mining and Energy", List.of("Engineering")),
                        Map.entry("Information Technology", List.of("Computer Science & IT")),
                        Map.entry("Health and Medical", List.of("Medical")),
                        Map.entry("Business, Finance and Accounting", List.of("Accounting", "Commerce")),
                        Map.entry("Education and Training", List.of("Education")),
                        Map.entry("Law and Public Safety", List.of("Law")),
                        Map.entry("Science and Environment", List.of("Science")),
                        Map.entry("Agriculture and Natural Resources", List.of("Science")),
                        Map.entry("Construction and Built Environment", List.of("Construction & Built Environment")),
                        Map.entry("Creative Arts and Media", List.of("Arts")),
                        Map.entry("Public Service and Administration", List.of("Government")));

        private final CareerRepository careers;
        private final CareerSubjectRepository careerSubjects;
        private final BursaryListingRepository bursaries;

        public CareerPathwayService(CareerRepository careers, CareerSubjectRepository careerSubjects,
                        BursaryListingRepository bursaries) {
                this.careers = careers;
                this.careerSubjects = careerSubjects;
                this.bursaries = bursaries;
        }

        @Transactional(readOnly = true)
        public CareerPathwayDto getPathway(Long careerId) {
                CareerEntity career = careers.findById(careerId)
                                .orElseThrow(() -> new EntityNotFoundException("Career not found with id " + careerId));

                List<SubjectItem> subjects = careerSubjects.findByCareerId(careerId).stream()
                                .map(link -> new SubjectItem(link.getSubject().getSubjectName(),
                                                link.getSubject().getSubjectGroup(),
                                                Boolean.TRUE.equals(link.getSubject().getIsLanguage())))
                                .toList();

                String field = career.getCareerField() == null ? null : career.getCareerField().getName();
                List<BursaryListingEntity> matches = field == null || !FIELD_TO_CATEGORIES.containsKey(field)
                                ? List.of()
                                : bursaries.findByBursaryCategory_CategoryNameInOrderByBursaryNameAsc(
                                                FIELD_TO_CATEGORIES.get(field));

                List<BursaryItem> items = matches.stream().limit(MAX_BURSARIES)
                                .map(b -> new BursaryItem(b.getId(), b.getBursaryName(),
                                                b.getBursaryCategory().getCategoryName(),
                                                b.getOfficialApplicationUrl() != null
                                                                && !b.getOfficialApplicationUrl().isBlank()
                                                                                ? b.getOfficialApplicationUrl()
                                                                                : b.getListingUrl()))
                                .toList();

                return new CareerPathwayDto(career.getId(), career.getCareerName(), field,
                                career.getSuggestedSchoolSubjects(), subjects, items, matches.size());
        }
}
