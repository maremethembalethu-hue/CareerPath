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
        return qualificationRepository.save(qualificationEntity);
    }

    @Override
    public List<QualificationEntity> getAllQualifications() {
        return StreamSupport.stream(qualificationRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public QualificationEntity updateQualification(Long id, QualificationEntity qualificationEntity) {
        if (!qualificationRepository.existsById(id)) {
            throw new EntityNotFoundException("Qualification not found with id " + id);
        }
        qualificationEntity.setId(id);
        return qualificationRepository.save(qualificationEntity);
    }

    @Override
    public Optional<QualificationEntity> getQualificationById(Long id) {
        return qualificationRepository.findById(id);
    }
}