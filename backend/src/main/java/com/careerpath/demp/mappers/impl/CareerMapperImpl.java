package com.careerpath.demp.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.careerpath.demp.domain.dto.CareerRequestDto;
import com.careerpath.demp.domain.dto.CareerResponseDto;
import com.careerpath.demp.domain.entities.CareerEntity;

@Component
public class CareerMapperImpl {

    private ModelMapper modelMapper;

    public CareerMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public CareerResponseDto mapTo(CareerEntity careerEntity) {
        return modelMapper.map(careerEntity, CareerResponseDto.class);
    }

    public CareerEntity mapFrom(CareerRequestDto careerResponseDto) {
        return modelMapper.map(careerResponseDto, CareerEntity.class);
    }

}
