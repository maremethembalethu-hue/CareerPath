package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.QualificationEntity;

@Repository
public interface QualificationRepository extends CrudRepository<QualificationEntity, Long> {
}
