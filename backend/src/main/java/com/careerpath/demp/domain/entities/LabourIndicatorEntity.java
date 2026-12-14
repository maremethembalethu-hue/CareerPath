package com.careerpath.demp.domain.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "labour_indicators")
@Getter
@Setter
@NoArgsConstructor
public class LabourIndicatorEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String indicator;

    // "value" is a reserved word in some databases, so the column gets another name
    @Column(name = "indicator_value", precision = 19, scale = 4)
    private BigDecimal value;

    private String period;

    private String unit;
}
