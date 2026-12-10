package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.entities.CareerEntity;

public interface CareerService {

    CareerEntity createCareer(CareerEntity careerEntity);

    List<CareerEntity> getAllCareers();

    CareerEntity updateCareer(Long id, CareerEntity careerEntity);

    Optional<CareerEntity> getCareerById(Long id);
}
