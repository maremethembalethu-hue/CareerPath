package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.dto.QualificationRequestDto;
import com.careerpath.demp.domain.entities.QualificationEntity;

public interface QualificationService {

    QualificationEntity createQualification(QualificationRequestDto qualificationListingDto);

    List<QualificationEntity> getAllQualifications();

    QualificationEntity updateQualification(Long id, QualificationRequestDto qualificationListingDto);

    Optional<QualificationEntity> getQualificationById(Long id);
}
