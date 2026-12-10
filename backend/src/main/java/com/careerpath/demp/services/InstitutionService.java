package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.entities.InstitutionEntity;

public interface InstitutionService {

    InstitutionEntity createInstitution(InstitutionEntity institutionEntity);

    List<InstitutionEntity> getAllInstitutions();

    InstitutionEntity updateInstitution(Long id, InstitutionEntity institutionEntity);

    Optional<InstitutionEntity> getInstitutionById(Long id);
}
