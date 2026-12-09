package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.AdmissionRequirementEntity;

@Repository
public interface AdmissionRequirementRepository extends CrudRepository<AdmissionRequirementEntity, Long> {

}
