package com.careerpath.demp.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.InstitutionEntity;
import com.careerpath.demp.services.InstitutionService;

public class InstitutionControllerIntegrationTests extends IntegrationTestBase {

    private final InstitutionService institutionService;

    @Autowired
    public InstitutionControllerIntegrationTests(InstitutionService institutionService) {
        this.institutionService = institutionService;
    }

    private InstitutionEntity saveInstitution() {
        return institutionService.createInstitution(TestDataUtil.createTestInstitutionA());
    }

    // Create

    @Test
    public void testThatCreateInstitutionReturnsHttp201Created() throws Exception {
        String json = toJson(TestDataUtil.createTestInstitutionJsonA());

        mockMvc.perform(post("/institutions").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated());
    }

    @Test
    public void testThatCreateInstitutionReturnsSavedInstitution() throws Exception {
        String json = toJson(TestDataUtil.createTestInstitutionJsonA());

        mockMvc.perform(post("/institutions").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.institutionName").value("University of Pretoria"))
                .andExpect(jsonPath("$.province").value("Gauteng"));
    }

    // List

    @Test
    public void testThatListInstitutionsReturnsHttpStatus200() throws Exception {
        mockMvc.perform(get("/institutions").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testThatListInstitutionsReturnsListOfInstitutions() throws Exception {
        saveInstitution();

        mockMvc.perform(get("/institutions").contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].institutionName").value("University of Pretoria"));
    }

    // Get one

    @Test
    public void testThatGetInstitutionReturnsInstitutionWhenItExists() throws Exception {
        InstitutionEntity saved = saveInstitution();

        mockMvc.perform(get("/institutions/" + saved.getId()).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.institutionName").value("University of Pretoria"));
    }

    @Test
    public void testThatGetInstitutionReturnsHttpStatus404WhenNoInstitutionExists() throws Exception {
        mockMvc.perform(get("/institutions/99999").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
