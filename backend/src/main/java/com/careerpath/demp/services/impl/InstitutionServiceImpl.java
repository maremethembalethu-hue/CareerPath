package com.careerpath.demp.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.careerpath.demp.domain.entities.InstitutionEntity;
import com.careerpath.demp.repositories.InstitutionRepository;
import com.careerpath.demp.services.InstitutionService;

@Service
public class InstitutionServiceImpl implements InstitutionService {

    private final InstitutionRepository institutionRepository;

    public InstitutionServiceImpl(InstitutionRepository institutionRepository) {
        this.institutionRepository = institutionRepository;
    }

    @Override
    public InstitutionEntity createInstitution(InstitutionEntity institutionEntity) {
        return institutionRepository.save(institutionEntity);
    }

    @Override
    public List<InstitutionEntity> getAllInstitutions() {
        return StreamSupport.stream(institutionRepository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    @Override
    public Optional<InstitutionEntity> getInstitutionById(Long id) {
        return institutionRepository.findById(id);
    }
}