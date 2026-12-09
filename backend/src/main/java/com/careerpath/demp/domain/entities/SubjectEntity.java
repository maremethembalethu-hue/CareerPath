package com.careerpath.demp.domain.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
@Table(name = "subject")

public class SubjectEntity {

    @Id
    private Long id;

    private String subjectName;

    private String phase;

    private String gradeBand;

    private String subjectGroup;

    private Boolean isLanguage;

    private String description;

}
