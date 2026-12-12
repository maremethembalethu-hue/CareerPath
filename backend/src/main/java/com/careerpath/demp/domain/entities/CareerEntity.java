package com.careerpath.demp.domain.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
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
@Table(name = "career")
public class CareerEntity {

    @Id
    private Long id;

    private String careerName;

    private String description;

    private String onetCode;

    private String ofoCode;

    private Boolean inDhetHighDemandList;

    private String licenceNote;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "careerField")
    private CareerFieldEntity careerField;

}
