package com.careerpath.demp.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CareerDto {

    private Long id;

    private String careerName;

    private String description;

    private String onetCode;

    private String ofoCode;

    private Boolean inDhetHighDemandList;

    private String licenceNote;

    private Long careerFieldId;

}
