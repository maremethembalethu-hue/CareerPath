package com.careerpath.demp.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "admissionRequirement")
public class AdmissionRequirementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private InstitutionEntity institution;

    private String sourceName;

    private Integer intakeYear;

    private Integer apsValue;

    @Column(columnDefinition = "TEXT")
    private String apsText;

    @Column(columnDefinition = "TEXT")
    private String subjectRequirement;

    @ManyToOne
    @JoinColumn(name = "institutionQualification")
    private InstitutionQualificationEntity institutionQualification;

}