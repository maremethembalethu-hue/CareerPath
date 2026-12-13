package com.careerpath.demp.domain.entities;

import jakarta.persistence.CascadeType;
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

    private Integer intakeYear;

    private Integer apsValue;

    private String apsText;

    private String subjectRequirement;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "institutionQualification")
    private InstitutionQualificationEntity institutionQualification;

}
