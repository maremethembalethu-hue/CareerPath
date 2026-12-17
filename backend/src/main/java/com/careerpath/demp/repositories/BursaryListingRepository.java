package com.careerpath.demp.repositories;

import java.util.Collection;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.careerpath.demp.domain.entities.BursaryListingEntity;

@Repository
public interface BursaryListingRepository extends CrudRepository<BursaryListingEntity, Long> {

    List<BursaryListingEntity> findByBursaryCategory_CategoryNameInOrderByBursaryNameAsc(Collection<String> names);
}
