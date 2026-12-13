package com.careerpath.demp.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.careerpath.demp.domain.dto.CareerRequestDto;
import com.careerpath.demp.domain.dto.CareerResponseDto;
import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.domain.entities.CareerFieldEntity;
import com.careerpath.demp.repositories.CareerFieldRepository;

import jakarta.persistence.EntityNotFoundException;

@Component
public class CareerMapperImpl {

    private final ModelMapper modelMapper;
    private final CareerFieldRepository careerFieldRepository;

    public CareerMapperImpl(
            ModelMapper modelMapper,
            CareerFieldRepository careerFieldRepository) {
        this.modelMapper = modelMapper;
        this.careerFieldRepository = careerFieldRepository;
    }

    public CareerResponseDto mapTo(CareerEntity careerEntity) {
        CareerResponseDto response = modelMapper.map(careerEntity, CareerResponseDto.class);

        if (careerEntity.getCareerField() != null) {
            response.setCareerFieldName(
                    careerEntity.getCareerField().getName());
        }

        return response;
    }

    public CareerEntity mapFrom(CareerRequestDto request) {
        CareerEntity career = modelMapper.map(request, CareerEntity.class);

        if (request.getCareerFieldId() != null) {
            CareerFieldEntity careerField = careerFieldRepository
                    .findById(request.getCareerFieldId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Career field not found with id "
                                    + request.getCareerFieldId()));

            career.setCareerField(careerField);
        }

        return career;
    }
}