package com.careerpath.demp.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.repositories.CareerRepository;
import com.careerpath.demp.services.CareerService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CareerServiceImpl implements CareerService {

    private final CareerRepository careerRepository;

    public CareerServiceImpl(CareerRepository careerRepository) {
        this.careerRepository = careerRepository;
    }

    @Override
    public CareerEntity createCareer(CareerEntity careerEntity) {
        return careerRepository.save(careerEntity);
    }

    @Override
    public List<CareerEntity> getAllCareers() {
        return StreamSupport.stream(careerRepository.findAll().spliterator(), false).collect(Collectors.toList());
    }

    @Override
    public CareerEntity updateCareer(Long id, CareerEntity careerEntity) {
        if (!careerRepository.existsById(id)) {
            throw new EntityNotFoundException("Career not found with id " + id);
        }
        careerEntity.setId(id);
        return careerRepository.save(careerEntity);
    }

    @Override
    public Optional<CareerEntity> getCareerById(Long id) {
        return careerRepository.findById(id);
    }
}