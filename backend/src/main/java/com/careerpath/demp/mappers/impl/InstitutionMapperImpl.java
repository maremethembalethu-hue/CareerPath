package com.careerpath.demp.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.careerpath.demp.domain.dto.InstitutionDto;
import com.careerpath.demp.domain.entities.InstitutionEntity;
import com.careerpath.demp.mappers.Mapper;

@Component
public class InstitutionMapperImpl implements Mapper<InstitutionEntity, InstitutionDto> {

    private ModelMapper modelMapper;

    public InstitutionMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public InstitutionDto mapTo(InstitutionEntity institutionEntity) {
        return modelMapper.map(institutionEntity, InstitutionDto.class);
    }

    @Override
    public InstitutionEntity mapFrom(InstitutionDto institutionDto) {
        return modelMapper.map(institutionDto, InstitutionEntity.class);
    }

}
