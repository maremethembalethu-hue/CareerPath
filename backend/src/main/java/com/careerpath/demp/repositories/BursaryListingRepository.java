package com.careerpath.demp.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.BursaryListingEntity;

@Repository
public interface BursaryListingRepository extends CrudRepository<BursaryListingEntity, Long> {

}
