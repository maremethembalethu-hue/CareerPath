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
@Table(name = "institution")

public class institutionEntity {
    @Id
    private Long id;

    private String institutionName;

    private String institutionType;

    private String province;

    private String city;

    private String officialWebsite;

    private String registrationInfo;

}
