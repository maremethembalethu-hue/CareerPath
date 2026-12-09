package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.dto.QualificationDto;
import com.careerpath.demp.domain.entities.QualificationEntity;

public interface QualificationService {

    QualificationEntity createQualification(QualificationDto qualificationListingDto);

    List<QualificationEntity> getAllQualifications();

    QualificationEntity updateQualification(Long id, QualificationDto qualificationListingDto);

    Optional<QualificationEntity> getQualificationById(Long id);
}
