package com.careerpath.demp.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.careerpath.demp.domain.entities.BursaryCategoryEntity;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.repositories.BursaryCategoryRepository;
import com.careerpath.demp.repositories.BursaryListingRepository;
import com.careerpath.demp.services.BursaryService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class BursaryServiceImpl implements BursaryService {

    private final BursaryListingRepository bursaryListingRepository;
    private final BursaryCategoryRepository bursaryCategoryRepository;

    public BursaryServiceImpl(
            BursaryListingRepository bursaryListingRepository,
            BursaryCategoryRepository bursaryCategoryRepository) {

        this.bursaryListingRepository = bursaryListingRepository;
        this.bursaryCategoryRepository = bursaryCategoryRepository;
    }

    @Override
    public BursaryListingEntity createBursary(
            BursaryListingEntity bursaryListingEntity) {

        // Retrieve the existing category
        Long categoryId = bursaryListingEntity.getBursaryCategory().getId();

        BursaryCategoryEntity category = bursaryCategoryRepository.findById(categoryId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Bursary category not found with id " + categoryId));

        // Associate the existing category with the bursary
        bursaryListingEntity.setBursaryCategory(category);

        return bursaryListingRepository.save(bursaryListingEntity);
    }

    @Override
    public List<BursaryListingEntity> getAllBursaries() {
        return StreamSupport.stream(bursaryListingRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public BursaryListingEntity updateBursary(Long id, BursaryListingEntity bursaryListingEntity) {
        if (!bursaryListingRepository.existsById(id)) {
            throw new EntityNotFoundException("Bursary not found with id " + id);
        }
        bursaryListingEntity.setId(id);
        return bursaryListingRepository.save(bursaryListingEntity);
    }

    @Override
    public Optional<BursaryListingEntity> getBursaryById(Long id) {
        return bursaryListingRepository.findById(id);

    }
}