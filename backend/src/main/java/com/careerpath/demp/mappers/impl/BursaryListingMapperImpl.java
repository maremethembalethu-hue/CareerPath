package com.careerpath.demp.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.careerpath.demp.domain.dto.BursaryListingDto;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.mappers.Mapper;

@Component
public class BursaryListingMapperImpl implements Mapper<BursaryListingEntity, BursaryListingDto> {

    private ModelMapper modelMapper;

    public BursaryListingMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public BursaryListingDto mapTo(BursaryListingEntity bursaryListingEntity) {
        return modelMapper.map(bursaryListingEntity, BursaryListingDto.class);
    }

    @Override
    public BursaryListingEntity mapFrom(BursaryListingDto bursaryListingDto) {
        return modelMapper.map(bursaryListingDto, BursaryListingEntity.class);
    }

}
