package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.entities.BursaryListingEntity;

public interface BursaryService {

    BursaryListingEntity createBursary(BursaryListingEntity bursaryListingEntity);

    List<BursaryListingEntity> getAllBursaries();

    BursaryListingEntity updateBursary(Long id, BursaryListingEntity bursaryListingEntity);

    Optional<BursaryListingEntity> getBursaryById(Long id);

}
