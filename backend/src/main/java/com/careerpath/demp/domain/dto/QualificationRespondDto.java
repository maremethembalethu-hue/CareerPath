package com.careerpath.demp.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class QualificationRespondDto {
    private Long id;

    private String saqaQualificationId;

    private String qualificationTitle;

    private String qualificationType;

    private String nqfLevel;

    private String searchTerm;
}
