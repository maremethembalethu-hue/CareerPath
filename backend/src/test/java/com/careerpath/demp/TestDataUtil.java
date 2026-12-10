package com.careerpath.demp;

import java.util.LinkedHashMap;
import java.util.Map;

import com.careerpath.demp.domain.entities.BursaryCategoryEntity;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.domain.entities.CareerFieldEntity;
import com.careerpath.demp.domain.entities.InstitutionEntity;
import com.careerpath.demp.domain.entities.QualificationEntity;
import com.careerpath.demp.domain.entities.SubjectEntity;

// Every test object is built here.

public final class TestDataUtil {

    private TestDataUtil() {
    }

    // Lookup tables

    public static CareerFieldEntity createTestCareerFieldA() {
        return CareerFieldEntity.builder()
                .name("Information Technology")
                .description("Software, networks and data")
                .build();
    }

    public static CareerFieldEntity createTestCareerFieldB() {
        return CareerFieldEntity.builder()
                .name("Engineering")
                .description("Design and construction")
                .build();
    }

    public static CareerFieldEntity createTestCareerFieldC() {
        return CareerFieldEntity.builder()
                .name("Health")
                .description("Clinical and allied health")
                .build();
    }

    public static BursaryCategoryEntity createTestBursaryCategoryA() {
        return BursaryCategoryEntity.builder().categoryName("STEM").build();
    }

    public static BursaryCategoryEntity createTestBursaryCategoryB() {
        return BursaryCategoryEntity.builder().categoryName("Health Sciences").build();
    }

    public static BursaryCategoryEntity createTestBursaryCategoryC() {
        return BursaryCategoryEntity.builder().categoryName("Commerce").build();
    }

    public static SubjectEntity createTestSubjectA() {
        return SubjectEntity.builder()
                .subjectName("Mathematics")
                .description("Pure mathematics")
                .build();
    }

    public static SubjectEntity createTestSubjectB() {
        return SubjectEntity.builder()
                .subjectName("Physical Sciences")
                .description("Physics and chemistry")
                .build();
    }

    public static SubjectEntity createTestSubjectC() {
        return SubjectEntity.builder()
                .subjectName("English Home Language")
                .description("Language of learning")
                .build();
    }

    // Career

    public static CareerEntity createTestCareerA(final CareerFieldEntity careerField) {
        return CareerEntity.builder()
                .careerFieldId(careerField.getId())
                .careerName("Software Developer")
                .description("Designs and builds software")
                .onetCode("15-1252.00")
                .ofoCode("251201")
                .build();
    }

    public static CareerEntity createTestCareerB(final CareerFieldEntity careerField) {
        return CareerEntity.builder()
                .careerFieldId(careerField.getId())
                .careerName("Civil Engineer")
                .description("Plans and oversees infrastructure")
                .onetCode("17-2051.00")
                .ofoCode("214201")
                .build();
    }

    public static CareerEntity createTestCareerC(final CareerFieldEntity careerField) {
        return CareerEntity.builder()
                .careerFieldId(careerField.getId())
                .careerName("Registered Nurse")
                .description("Provides patient care")
                .onetCode("29-1141.00")
                .ofoCode("222101")
                .build();
    }

    public static Map<String, Object> createTestCareerJsonA(final CareerFieldEntity careerField) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("careerFieldId", careerField.getId());
        body.put("careerName", "Software Developer");
        body.put("description", "Designs and builds software");
        body.put("onetCode", "15-1252.00");
        body.put("ofoCode", "251201");
        return body;
    }

    // Institution

    public static InstitutionEntity createTestInstitutionA() {
        return InstitutionEntity.builder()
                .institutionName("University of Pretoria")
                .institutionType("University")
                .province("Gauteng")
                .city("Pretoria")
                .officialWebsite("https://www.up.ac.za")
                .build();
    }

    public static InstitutionEntity createTestInstitutionB() {
        return InstitutionEntity.builder()
                .institutionName("University of Cape Town")
                .institutionType("University")
                .province("Western Cape")
                .city("Cape Town")
                .officialWebsite("https://www.uct.ac.za")
                .build();
    }

    public static InstitutionEntity createTestInstitutionC() {
        return InstitutionEntity.builder()
                .institutionName("Tshwane University of Technology")
                .institutionType("University of Technology")
                .province("Gauteng")
                .city("Pretoria")
                .officialWebsite("https://www.tut.ac.za")
                .build();
    }

    public static Map<String, Object> createTestInstitutionJsonA() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("institutionName", "University of Pretoria");
        body.put("institutionType", "University");
        body.put("province", "Gauteng");
        body.put("city", "Pretoria");
        body.put("officialWebsite", "https://www.up.ac.za");
        return body;
    }

    // Qualification

    public static QualificationEntity createTestQualificationA() {
        return QualificationEntity.builder()
                .qualificationTitle("BSc Computer Science")
                .qualificationType("Bachelor's Degree")
                .nqfLevel("7")
                .searchTerm("computer science")
                .build();
    }

    public static QualificationEntity createTestQualificationB() {
        return QualificationEntity.builder()
                .qualificationTitle("Diploma in Nursing")
                .qualificationType("Diploma")
                .nqfLevel("6")
                .searchTerm("nursing")
                .build();
    }

    public static QualificationEntity createTestQualificationC() {
        return QualificationEntity.builder()
                .qualificationTitle("Higher Certificate in Engineering")
                .qualificationType("Higher Certificate")
                .nqfLevel("5")
                .searchTerm("engineering")
                .build();
    }

    public static Map<String, Object> createTestQualificationJsonA() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("saqaQualificationId", "SAQA-101");
        body.put("qualificationTitle", "BSc Computer Science");
        body.put("qualificationType", "Bachelor's Degree");
        body.put("nqfLevel", "7");
        body.put("searchTerm", "computer science");
        return body;
    }

    // Bursary

    public static BursaryListingEntity createTestBursaryListingA(final BursaryCategoryEntity category) {
        return BursaryListingEntity.builder()
                .bursaryCategoryId(category.getId())
                .bursaryName("Sasol STEM Bursary")
                .listingUrl("https://example.org/listing/sasol")
                .officialApplicationUrl("https://example.org/apply/sasol")
                .sourceSite("example.org")
                .build();
    }

    public static BursaryListingEntity createTestBursaryListingB(final BursaryCategoryEntity category) {
        return BursaryListingEntity.builder()
                .bursaryCategoryId(category.getId())
                .bursaryName("Discovery Health Bursary")
                .listingUrl("https://example.org/listing/discovery")
                .officialApplicationUrl("https://example.org/apply/discovery")
                .sourceSite("example.org")
                .build();
    }

    public static BursaryListingEntity createTestBursaryListingC(final BursaryCategoryEntity category) {
        return BursaryListingEntity.builder()
                .bursaryCategoryId(category.getId())
                .bursaryName("Absa Commerce Bursary")
                .listingUrl("https://example.org/listing/absa")
                .officialApplicationUrl("https://example.org/apply/absa")
                .sourceSite("example.org")
                .build();
    }

    public static Map<String, Object> createTestBursaryJsonA(final BursaryCategoryEntity category) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("bursaryCategoryId", category.getId());
        body.put("bursaryName", "Sasol STEM Bursary");
        body.put("listingUrl", "https://example.org/listing/sasol");
        body.put("officialApplicationUrl", "https://example.org/apply/sasol");
        body.put("sourceSite", "example.org");
        return body;
    }
}
