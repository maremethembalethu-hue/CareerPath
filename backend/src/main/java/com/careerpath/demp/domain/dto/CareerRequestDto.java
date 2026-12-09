package com.careerpath.demp.domain.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CareerRequestDto {

    private String careerName;

    private String description;

    private Long careerFieldId;

    private List<Long> subjectIds;

    private String onetCode;

    private String ofoCode;
}
