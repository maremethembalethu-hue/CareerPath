package com.careerpath.demp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.careerpath.demp.domain.dto.CareerRequestDto;
import com.careerpath.demp.domain.dto.CareerResponseDto;
import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.mappers.Mapper;
import com.careerpath.demp.mappers.impl.CareerMapperImpl;
import com.careerpath.demp.services.CareerService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/careers")
public class CareerController {

    private CareerService careerService;
    private CareerMapperImpl careerMapper;

    public CareerController(CareerMapperImpl careerMapper,
            CareerService careerService) {
        this.careerMapper = careerMapper;
        this.careerService = careerService;
    }

    @GetMapping
    public List<CareerResponseDto> getAllCareers() {
        List<CareerEntity> careers = careerService.getAllCareers();
        return careers.stream()
                .map(careerMapper::mapTo)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CareerResponseDto> getCareer(@PathVariable("id") Long id) {
        Optional<CareerEntity> findCareer = careerService.getCareerById(id);

        return findCareer.map(careerEntity -> {
            CareerResponseDto careerResponseDto = careerMapper.mapTo(careerEntity);
            return new ResponseEntity<>(careerResponseDto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @PostMapping
    public ResponseEntity<CareerResponseDto> createCareer(@RequestBody CareerRequestDto careerRequestDto) {
        CareerEntity careerEntity = careerMapper.mapFrom(careerRequestDto);
        CareerEntity savedCareerEntity = careerService.createCareer(careerEntity);

        return new ResponseEntity<>(careerMapper.mapTo(savedCareerEntity), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CareerResponseDto> updateCareer(@PathVariable("id") Long id,
            @RequestBody CareerRequestDto careerRequestDto) {

        CareerEntity careerEntity = careerMapper.mapFrom(careerRequestDto);
        CareerEntity updatesCareerEntity = careerService.updateCareer(id, careerEntity);
        return new ResponseEntity<>(careerMapper.mapTo(updatesCareerEntity), HttpStatus.OK);
    }

}