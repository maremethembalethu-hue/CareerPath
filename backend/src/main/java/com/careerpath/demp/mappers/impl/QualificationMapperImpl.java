package com.careerpath.demp.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.careerpath.demp.domain.dto.QualificationDto;
import com.careerpath.demp.domain.entities.QualificationEntity;
import com.careerpath.demp.mappers.Mapper;

@Component
public class QualificationMapperImpl implements Mapper<QualificationEntity, QualificationDto> {

    private ModelMapper modelMapper;

    public QualificationMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public QualificationDto mapTo(QualificationEntity qualificationEntity) {
        return modelMapper.map(qualificationEntity, QualificationDto.class);
    }

    @Override
    public QualificationEntity mapFrom(QualificationDto qualificationDto) {
        return modelMapper.map(qualificationDto, QualificationEntity.class);
    }

}
