package com.careerpath.demp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.careerpath.demp.domain.dto.QualificationDto;
import com.careerpath.demp.domain.entities.QualificationEntity;
import com.careerpath.demp.mappers.Mapper;
import com.careerpath.demp.services.QualificationService;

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
@RequestMapping("/qualifications")
public class QualificationController {

    private QualificationService qualificationService;
    private Mapper<QualificationEntity, QualificationDto> qualificationMapper;

    public QualificationController(Mapper<QualificationEntity, QualificationDto> qualificationMapper,
            QualificationService qualificationService) {
        this.qualificationMapper = qualificationMapper;
        this.qualificationService = qualificationService;
    }

    @GetMapping
    public List<QualificationDto> getAllQualifications() {
        List<QualificationEntity> qualifications = qualificationService.getAllQualifications();
        return qualifications.stream()
                .map(qualificationMapper::mapTo)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QualificationDto> getQualification(@PathVariable("id") Long id) {
        Optional<QualificationEntity> findQualification = qualificationService.getQualificationById(id);

        return findQualification.map(QualificationEntity -> {
            QualificationDto QualificationDto = qualificationMapper.mapTo(QualificationEntity);
            return new ResponseEntity<>(QualificationDto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @PostMapping
    public ResponseEntity<QualificationDto> createQualification(@RequestBody QualificationDto qualificationDto) {
        QualificationEntity qualificationEntity = qualificationMapper.mapFrom(qualificationDto);
        QualificationEntity savedQualificationEntity = qualificationService.createQualification(qualificationEntity);

        return new ResponseEntity<>(qualificationMapper.mapTo(savedQualificationEntity), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QualificationDto> updateQualification(@PathVariable("id") Long id,
            @RequestBody QualificationDto qualificationDto) {

        QualificationEntity qualificationEntity = qualificationMapper.mapFrom(qualificationDto);
        QualificationEntity updatesQualificationEntity = qualificationService.updateQualification(id,
                qualificationEntity);
        return new ResponseEntity<>(qualificationMapper.mapTo(updatesQualificationEntity), HttpStatus.OK);
    }

}
