package com.careerpath.demp.imports;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.repositories.CareerFieldRepository;
import com.careerpath.demp.repositories.CareerRepository;
import com.careerpath.demp.repositories.InstitutionRepository;
import com.careerpath.demp.repositories.SubjectRepository;

public class CsvImportServiceIntegrationTests extends IntegrationTestBase {

    @TempDir
    Path tempDir;

    private final CsvImportService importService;
    private final InstitutionRepository institutionRepository;
    private final CareerRepository careerRepository;
    private final CareerFieldRepository careerFieldRepository;
    private final SubjectRepository subjectRepository;

    @Autowired
    public CsvImportServiceIntegrationTests(CsvImportService importService,
            InstitutionRepository institutionRepository,
            CareerRepository careerRepository,
            CareerFieldRepository careerFieldRepository,
            SubjectRepository subjectRepository) {
        this.importService = importService;
        this.institutionRepository = institutionRepository;
        this.careerRepository = careerRepository;
        this.careerFieldRepository = careerFieldRepository;
        this.subjectRepository = subjectRepository;
    }

    @BeforeEach
    void writeSampleFiles() throws IOException {
        Files.writeString(tempDir.resolve("institutions.csv"),
                "id,institution_name,institution_type,province,city\n"
                        + "1,University of Pretoria,public university,Gauteng,Pretoria\n"
                        + "2,University of Cape Town,public university,Western Cape,Cape Town\n");
        Files.writeString(tempDir.resolve("subjects.csv"),
                "id,subject_name,phase,is_language\n"
                        + "1,Mathematics,FET,false\n"
                        + "2,English Home Language,FET,true\n");
        Files.writeString(tempDir.resolve("careers.csv"),
                "id,career_name,career_field,description,suggested_school_subjects\n"
                        + "1,Software Developer,Information Technology,\"Builds, tests and maintains software\",Mathematics;English Home Language\n"
                        + "2,Network Engineer,Information Technology,Builds networks,Mathematics\n");
    }

    @Test
    public void testThatInstitutionsSubjectsAndCareersAreImported() {
        ImportReport report = importService.run(tempDir);

        assertThat(report.totalFailed()).isZero();
        assertThat(institutionRepository.count()).isEqualTo(2);
        assertThat(subjectRepository.count()).isEqualTo(2);
        assertThat(careerRepository.count()).isEqualTo(2);
        // two careers share one career field, so only one field is created
        assertThat(careerFieldRepository.count()).isEqualTo(1);
    }

    @Test
    public void testThatRunningTheImportTwiceDoesNotCreateDuplicates() {
        importService.run(tempDir);
        importService.run(tempDir);

        assertThat(institutionRepository.count()).isEqualTo(2);
        assertThat(careerRepository.count()).isEqualTo(2);
    }
}
