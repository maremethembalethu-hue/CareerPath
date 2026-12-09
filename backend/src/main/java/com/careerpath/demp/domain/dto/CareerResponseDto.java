package com.careerpath.demp.domain.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CareerResponseDto {

    private Long id;

    private String careerName;

    private String description;

    private String careerFieldName;

    private List<String> suggestedSchoolSubjects;

    private String riasecCode;

    private String onetCode;

    private String ofoCode;

}
