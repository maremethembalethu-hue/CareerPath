package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.CareerFieldEntity;

@Repository
public interface CareerFieldRepository extends CrudRepository<CareerFieldEntity, Long> {
}
