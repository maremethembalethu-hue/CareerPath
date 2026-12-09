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
@Table(name = "dataSource")

public class DataSourceEntity {

    @Id
    private Long id;

    private String sourceName;

    private String sourceUrl;

    private String sourceType;

}
