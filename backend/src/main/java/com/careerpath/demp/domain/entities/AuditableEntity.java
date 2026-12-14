package com.careerpath.demp.domain.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

/**
 * Source and data-quality columns found in the CSV files.
 * The three new entities below extend it. You can add "extends AuditableEntity"
 * to your existing entities later so their source columns are stored too.
 */
@MappedSuperclass
@Getter
@Setter
public abstract class AuditableEntity {

    // The "id" column of the CSV row (the database generates its own id)
    private Long sourceRecordId;

    private String sourceId;

    @Column(columnDefinition = "TEXT")
    private String sourceUrl;

    @Column(columnDefinition = "TEXT")
    private String sourceDocument;

    private LocalDate dateAccessed;

    private String confidence;

    private String verificationStatus;

    private String dataOrigin;

    @Column(columnDefinition = "TEXT")
    private String augmentation;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
