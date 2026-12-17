package com.careerpath.demp.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.careerpath.demp.domain.dto.CareerPathwayDto;
import com.careerpath.demp.services.CareerPathwayService;

@RestController
public class CareerPathwayController {

    private final CareerPathwayService service;

    public CareerPathwayController(CareerPathwayService service) {
        this.service = service;
    }

    @GetMapping("/careers/{id}/pathway")
    public CareerPathwayDto getPathway(@PathVariable Long id) {
        return service.getPathway(id);
    }
}
