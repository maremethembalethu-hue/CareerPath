package com.careerpath.demp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.careerpath.demp.domain.dto.InstitutionDto;
import com.careerpath.demp.domain.entities.InstitutionEntity;
import com.careerpath.demp.mappers.Mapper;
import com.careerpath.demp.services.InstitutionService;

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
@RequestMapping("/institutions")
public class InstitutionController {

    private InstitutionService institutionService;
    private Mapper<InstitutionEntity, InstitutionDto> institutionMapper;

    public InstitutionController(Mapper<InstitutionEntity, InstitutionDto> InstitutionMapper,
            InstitutionService institutionService) {
        this.institutionMapper = InstitutionMapper;
        this.institutionService = institutionService;
    }

    @GetMapping
    public List<InstitutionDto> getAllInstitutions() {
        List<InstitutionEntity> institutions = institutionService.getAllInstitutions();
        return institutions.stream()
                .map(institutionMapper::mapTo)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstitutionDto> getInstitution(@PathVariable("id") Long id) {
        Optional<InstitutionEntity> findInstitution = institutionService.getInstitutionById(id);

        return findInstitution.map(institutionEntity -> {
            InstitutionDto institutionDto = institutionMapper.mapTo(institutionEntity);
            return new ResponseEntity<>(institutionDto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @PostMapping
    public ResponseEntity<InstitutionDto> createInstitution(@RequestBody InstitutionDto InstitutionDto) {
        InstitutionEntity InstitutionEntity = institutionMapper.mapFrom(InstitutionDto);
        InstitutionEntity savedInstitutionEntity = institutionService.createInstitution(InstitutionEntity);

        return new ResponseEntity<>(institutionMapper.mapTo(savedInstitutionEntity), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstitutionDto> updateInstitution(@PathVariable("id") Long id,
            @RequestBody InstitutionDto institutionDto) {

        InstitutionEntity institutionEntity = institutionMapper.mapFrom(institutionDto);
        InstitutionEntity updatesInstitutionEntity = institutionService.updateInstitution(id, institutionEntity);
        return new ResponseEntity<>(institutionMapper.mapTo(updatesInstitutionEntity), HttpStatus.OK);
    }

}
