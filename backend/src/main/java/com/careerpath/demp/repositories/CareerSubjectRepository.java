package com.careerpath.demp.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.CareerSubjectEntity;

@Repository
public interface CareerSubjectRepository extends CrudRepository<CareerSubjectEntity, Long> {

    List<CareerSubjectEntity> findByCareerId(Long careerId);
}
