package com.careerpath.demp.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.careerpath.demp.domain.entities.QualificationEntity;
import com.careerpath.demp.repositories.QualificationRepository;
import com.careerpath.demp.services.QualificationService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class QualificationServiceImpl implements QualificationService {

    private final QualificationRepository qualificationRepository;

    public QualificationServiceImpl(QualificationRepository qualificationRepository) {
        this.qualificationRepository = qualificationRepository;
    }

    @Override
    public QualificationEntity createQualification(QualificationEntity qualificationEntity) {
        qualificationEntity.setId(null);
        return qualificationRepository.save(qualificationEntity);
    }

    @Override
    public List<QualificationEntity> getAllQualifications() {
        return StreamSupport.stream(qualificationRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public QualificationEntity updateQualification(Long id, QualificationEntity qualificationEntity) {
        QualificationEntity existingQualification = qualificationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Qualification not found with id " + id));

        // // Update the fields
        existingQualification.setQualificationTitle(qualificationEntity.getQualificationTitle());
        existingQualification.setQualificationType(qualificationEntity.getQualificationType());
        existingQualification.setNqfLevel(qualificationEntity.getNqfLevel());
        existingQualification.setSearchTerm(qualificationEntity.getSearchTerm());

        return qualificationRepository.save(existingQualification);
    }

    @Override
    public Optional<QualificationEntity> getQualificationById(Long id) {
        return qualificationRepository.findById(id);
    }
}