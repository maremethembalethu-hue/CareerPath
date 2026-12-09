package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.BursaryCategoryEntity;

@Repository
public interface BursaryCategoryRepository extends CrudRepository<BursaryCategoryEntity, Long> {

}
