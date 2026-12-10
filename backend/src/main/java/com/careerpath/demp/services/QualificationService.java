package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.entities.QualificationEntity;

public interface QualificationService {

    QualificationEntity createQualification(QualificationEntity qualificationListingEntity);

    List<QualificationEntity> getAllQualifications();

    QualificationEntity updateQualification(Long id, QualificationEntity qualificationListingEntity);

    Optional<QualificationEntity> getQualificationById(Long id);
}
