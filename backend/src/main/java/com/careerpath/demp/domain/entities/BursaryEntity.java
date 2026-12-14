package com.careerpath.demp.domain.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Detailed bursary records (bursaries.csv). The directory listings (bursary_index.csv)
// stay in BursaryListingEntity.
@Entity
@Table(name = "bursaries")
@Getter
@Setter
@NoArgsConstructor
public class BursaryEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bursary_category_id")
    private BursaryCategoryEntity bursaryCategory;

    private String bursaryName;

    private String organisation;

    @Column(columnDefinition = "TEXT")
    private String fieldsOfStudy;

    private String studyLevel;

    @Column(columnDefinition = "TEXT")
    private String minimumAcademicRequirements;

    @Column(columnDefinition = "TEXT")
    private String citizenshipRequirements;

    @Column(columnDefinition = "TEXT")
    private String financialEligibility;

    @Column(columnDefinition = "TEXT")
    private String benefitsCovered;

    private LocalDate openingDate;

    private LocalDate closingDate;

    private Integer applicationYear;

    @Column(columnDefinition = "TEXT")
    private String applicationInstructions;

    @Column(columnDefinition = "TEXT")
    private String officialApplicationUrl;

    @Column(columnDefinition = "TEXT")
    private String summary;
}
