package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.CareerEntity;

@Repository
public interface CareerRepository extends CrudRepository<CareerEntity, Long> {
}
