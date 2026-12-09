package com.careerpath.demp.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class BursaryListingDto {

    private Long id;

    private Long bursaryCategoryId;

    private String bursaryName;

    private String listingUrl;

    private String officialApplicationUrl;

    private String sourceSite;
}
