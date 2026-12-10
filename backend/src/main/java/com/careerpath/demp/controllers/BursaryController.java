package com.careerpath.demp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.careerpath.demp.domain.dto.BursaryListingDto;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.mappers.Mapper;
import com.careerpath.demp.services.BursaryService;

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
@RequestMapping("/bursaries")
public class BursaryController {

    private BursaryService bursaryService;
    private Mapper<BursaryListingEntity, BursaryListingDto> bursaryMapper;

    public BursaryController(Mapper<BursaryListingEntity, BursaryListingDto> bursaryMapper,
            BursaryService bursaryService) {
        this.bursaryMapper = bursaryMapper;
        this.bursaryService = bursaryService;
    }

    @GetMapping
    public List<BursaryListingDto> getAllBursaries() {
        List<BursaryListingEntity> bursaries = bursaryService.getAllBursaries();
        return bursaries.stream()
                .map(bursaryMapper::mapTo)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BursaryListingDto> getBursary(@PathVariable("id") Long id) {
        Optional<BursaryListingEntity> findBursary = bursaryService.getBursaryById(id);

        return findBursary.map(bursaryEntity -> {
            BursaryListingDto bursaryListingDto = bursaryMapper.mapTo(bursaryEntity);
            return new ResponseEntity<>(bursaryListingDto, HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @PostMapping
    public ResponseEntity<BursaryListingDto> createBursary(@RequestBody BursaryListingDto bursaryListingDto) {
        BursaryListingEntity bursaryListingEntity = bursaryMapper.mapFrom(bursaryListingDto);
        BursaryListingEntity savedBursaryListingEntity = bursaryService.createBursary(bursaryListingEntity);

        return new ResponseEntity<>(bursaryMapper.mapTo(savedBursaryListingEntity), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BursaryListingDto> updateBursary(@PathVariable("id") Long id,
            @RequestBody BursaryListingDto bursaryListingDto) {

        BursaryListingEntity bursaryListingEntity = bursaryMapper.mapFrom(bursaryListingDto);
        BursaryListingEntity updatesBursaryListingEntity = bursaryService.updateBursary(id, bursaryListingEntity);
        return new ResponseEntity<>(bursaryMapper.mapTo(updatesBursaryListingEntity), HttpStatus.OK);
    }

}
