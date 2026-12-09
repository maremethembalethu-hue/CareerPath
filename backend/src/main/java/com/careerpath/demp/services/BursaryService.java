package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.dto.BursaryListingDto;
import com.careerpath.demp.domain.entities.BursaryListingEntity;

public interface BursaryService {

    BursaryListingEntity createBursary(BursaryListingDto bursaryListingDto);

    List<BursaryListingEntity> getAllBursaries();

    BursaryListingEntity updateBursary(Long id, BursaryListingDto bursaryListingDto);

    Optional<BursaryListingEntity> getBursaryById(Long id);

}
