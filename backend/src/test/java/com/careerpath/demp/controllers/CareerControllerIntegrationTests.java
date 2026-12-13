package com.careerpath.demp.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.CareerEntity;
import com.careerpath.demp.domain.entities.CareerFieldEntity;
import com.careerpath.demp.repositories.CareerFieldRepository;
import com.careerpath.demp.services.CareerService;

public class CareerControllerIntegrationTests extends IntegrationTestBase {

    private final CareerService careerService;
    private final CareerFieldRepository careerFieldRepository;

    @Autowired
    public CareerControllerIntegrationTests(CareerService careerService,
            CareerFieldRepository careerFieldRepository) {
        this.careerService = careerService;
        this.careerFieldRepository = careerFieldRepository;
    }

    private CareerFieldEntity saveCareerField() {
        return careerFieldRepository.save(TestDataUtil.createTestCareerFieldA());
    }

    private CareerEntity saveCareer(CareerFieldEntity careerField) {
        return careerService.createCareer(TestDataUtil.createTestCareerA(careerField));
    }

    // Create

    @Test
    public void testThatCreateCareerReturnsHttp201Created() throws Exception {
        String json = toJson(TestDataUtil.createTestCareerJsonA(saveCareerField()));

        mockMvc.perform(post("/careers").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated());
    }

    @Test
    public void testThatCreateCareerReturnsSavedCareer() throws Exception {
        CareerFieldEntity careerField = saveCareerField();
        String json = toJson(TestDataUtil.createTestCareerJsonA(careerField));

        mockMvc.perform(post("/careers").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.careerName").value("Software Developer"))
                .andExpect(jsonPath("$.careerFieldName").value("Information Technology"));
    }

    // List

    @Test
    public void testThatListCareersReturnsHttpStatus200() throws Exception {
        mockMvc.perform(get("/careers").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testThatListCareersReturnsListOfCareers() throws Exception {
        CareerFieldEntity careerField = saveCareerField();
        saveCareer(careerField);

        mockMvc.perform(get("/careers").contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].careerName").value("Software Developer"))
                .andExpect(jsonPath("$[0].careerFieldName").value("Information Technology"));
    }

    // Get one

    @Test
    public void testThatGetCareerReturnsCareerWhenItExists() throws Exception {
        CareerEntity saved = saveCareer(saveCareerField());

        mockMvc.perform(get("/careers/" + saved.getId()).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.careerName").value("Software Developer"));
    }

    @Test
    public void testThatGetCareerReturnsHttpStatus404WhenNoCareerExists() throws Exception {
        mockMvc.perform(get("/careers/99999").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    // Full update (PUT)

    @Test
    public void testThatFullUpdateCareerReturnsUpdatedCareer() throws Exception {
        CareerFieldEntity careerField = saveCareerField();
        CareerEntity saved = saveCareer(careerField);

        Map<String, Object> body = TestDataUtil.createTestCareerJsonA(careerField);
        body.put("careerName", "UPDATED");

        mockMvc.perform(put("/careers/" + saved.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(body)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.careerName").value("UPDATED"))
                .andExpect(jsonPath("$.careerFieldName").value("Information Technology"));
    }

    // Needs GlobalExceptionHandler: without it the service's
    // EntityNotFoundException is a 500.
    @Test
    public void testThatFullUpdateCareerReturnsHttpStatus404WhenNoCareerExists() throws Exception {
        String json = toJson(TestDataUtil.createTestCareerJsonA(saveCareerField()));

        mockMvc.perform(put("/careers/99999").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isNotFound());
    }
}
