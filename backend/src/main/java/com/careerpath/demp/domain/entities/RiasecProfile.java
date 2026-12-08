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
@Table(name = "riasecprofile")

public class RiasecProfile {

    @Id
    private Long id;

    private String firstCode;

    private String secondCode;

    private String confidence;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "careerfield")
    private Long careerFieldId;

}