package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.InstitutionEntity;

@Repository
public interface InstitutionRepository extends CrudRepository<InstitutionEntity, Long> {

}
