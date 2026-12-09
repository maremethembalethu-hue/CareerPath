package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.SubjectEntity;

@Repository
public interface SubjectRepository extends CrudRepository<SubjectEntity, Long> {
}
