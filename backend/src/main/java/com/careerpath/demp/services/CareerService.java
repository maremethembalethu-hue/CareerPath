package com.careerpath.demp.services;

import java.util.List;
import java.util.Optional;

import com.careerpath.demp.domain.dto.CareerRequestDto;
import com.careerpath.demp.domain.entities.CareerEntity;

public interface CareerService {

    CareerEntity createCareer(CareerRequestDto careerRequestDto);

    List<CareerEntity> getAllCareeries();

    CareerEntity updateCareer(Long id, CareerRequestDto careerRequestDto);

    Optional<CareerEntity> getCareerById(Long id);
}
