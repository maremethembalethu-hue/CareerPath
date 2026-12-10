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
import com.careerpath.demp.domain.entities.QualificationEntity;
import com.careerpath.demp.services.QualificationService;

public class QualificationControllerIntegrationTests extends IntegrationTestBase {

    private final QualificationService qualificationService;

    @Autowired
    public QualificationControllerIntegrationTests(QualificationService qualificationService) {
        this.qualificationService = qualificationService;
    }

    private QualificationEntity saveQualification() {
        return qualificationService.createQualification(TestDataUtil.createTestQualificationA());
    }

    // Create

    @Test
    public void testThatCreateQualificationReturnsHttp201Created() throws Exception {
        String json = toJson(TestDataUtil.createTestQualificationJsonA());

        mockMvc.perform(post("/qualifications").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated());
    }

    @Test
    public void testThatCreateQualificationReturnsSavedQualification() throws Exception {
        String json = toJson(TestDataUtil.createTestQualificationJsonA());

        mockMvc.perform(post("/qualifications").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.qualificationTitle").value("BSc Computer Science"))
                .andExpect(jsonPath("$.nqfLevel").value("7"));
    }

    // List

    @Test
    public void testThatListQualificationsReturnsHttpStatus200() throws Exception {
        mockMvc.perform(get("/qualifications").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testThatListQualificationsReturnsListOfQualifications() throws Exception {
        saveQualification();

        mockMvc.perform(get("/qualifications").contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].qualificationTitle").value("BSc Computer Science"));
    }

    // Get one

    @Test
    public void testThatGetQualificationReturnsQualificationWhenItExists() throws Exception {
        QualificationEntity saved = saveQualification();

        mockMvc.perform(get("/qualifications/" + saved.getId()).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.qualificationTitle").value("BSc Computer Science"));
    }

    @Test
    public void testThatGetQualificationReturnsHttpStatus404WhenNoQualificationExists() throws Exception {
        mockMvc.perform(get("/qualifications/99999").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    // Full update (PUT)

    @Test
    public void testThatFullUpdateQualificationReturnsUpdatedQualification() throws Exception {
        QualificationEntity saved = saveQualification();

        Map<String, Object> body = TestDataUtil.createTestQualificationJsonA();
        body.put("qualificationTitle", "UPDATED");

        mockMvc.perform(put("/qualifications/" + saved.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(body)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.qualificationTitle").value("UPDATED"));
    }

    // Needs GlobalExceptionHandler: without it the service's EntityNotFoundException is a 500.
    @Test
    public void testThatFullUpdateQualificationReturnsHttpStatus404WhenNoQualificationExists() throws Exception {
        String json = toJson(TestDataUtil.createTestQualificationJsonA());

        mockMvc.perform(put("/qualifications/99999").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isNotFound());
    }
}
