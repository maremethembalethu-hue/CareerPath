package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.ApplicationPeriodEntity;

@Repository
public interface ApplicationPeriodRepository extends CrudRepository<ApplicationPeriodEntity, Long> {
}
