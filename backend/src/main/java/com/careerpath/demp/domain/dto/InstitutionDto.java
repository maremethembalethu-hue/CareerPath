package com.careerpath.demp.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class InstitutionDto {

    private Long id;

    private String institutionName;

    private String institutionType;

    private String province;

    private String city;

    private String officialWebsite;

    private String registrationInfo;
}
