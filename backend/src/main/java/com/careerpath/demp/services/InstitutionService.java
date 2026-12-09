package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.dto.InstitutionDto;
import com.careerpath.demp.domain.entities.InstitutionEntity;

public interface InstitutionService {

    InstitutionEntity createInstitution(InstitutionDto institutionDto);

    List<InstitutionEntity> getAllinstitutions();

    InstitutionEntity updateInstitution(Long id, InstitutionDto institutionDto);

    Optional<InstitutionEntity> getInstitutionById(Long id);
}
