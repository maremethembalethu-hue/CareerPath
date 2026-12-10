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
import com.careerpath.demp.domain.entities.BursaryCategoryEntity;
import com.careerpath.demp.domain.entities.BursaryListingEntity;
import com.careerpath.demp.repositories.BursaryCategoryRepository;
import com.careerpath.demp.services.BursaryService;

public class BursaryControllerIntegrationTests extends IntegrationTestBase {

    private final BursaryService bursaryService;
    private final BursaryCategoryRepository categoryRepository;

    @Autowired
    public BursaryControllerIntegrationTests(BursaryService bursaryService,
            BursaryCategoryRepository categoryRepository) {
        this.bursaryService = bursaryService;
        this.categoryRepository = categoryRepository;
    }

    // A bursary points at a category row, so the category is saved first.
    private BursaryCategoryEntity saveCategory() {
        return categoryRepository.save(TestDataUtil.createTestBursaryCategoryA());
    }

    private BursaryListingEntity saveBursary(BursaryCategoryEntity category) {
        return bursaryService.createBursary(TestDataUtil.createTestBursaryListingA(category));
    }

    // Create

    @Test
    public void testThatCreateBursaryReturnsHttp201Created() throws Exception {
        String json = toJson(TestDataUtil.createTestBursaryJsonA(saveCategory()));

        mockMvc.perform(post("/bursaries").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated());
    }

    @Test
    public void testThatCreateBursaryReturnsSavedBursary() throws Exception {
        BursaryCategoryEntity category = saveCategory();
        String json = toJson(TestDataUtil.createTestBursaryJsonA(category));

        mockMvc.perform(post("/bursaries").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.bursaryName").value("Sasol STEM Bursary"))
                .andExpect(jsonPath("$.bursaryCategoryId").value(category.getId()));
    }

    // List

    @Test
    public void testThatListBursariesReturnsHttpStatus200() throws Exception {
        mockMvc.perform(get("/bursaries").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testThatListBursariesReturnsListOfBursaries() throws Exception {
        BursaryCategoryEntity category = saveCategory();
        saveBursary(category);

        mockMvc.perform(get("/bursaries").contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").isNumber())
                .andExpect(jsonPath("$[0].bursaryName").value("Sasol STEM Bursary"))
                .andExpect(jsonPath("$[0].bursaryCategoryId").value(category.getId()));
    }

    // Get one

    @Test
    public void testThatGetBursaryReturnsBursaryWhenItExists() throws Exception {
        BursaryListingEntity saved = saveBursary(saveCategory());

        mockMvc.perform(get("/bursaries/" + saved.getId()).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.bursaryName").value("Sasol STEM Bursary"));
    }

    @Test
    public void testThatGetBursaryReturnsHttpStatus404WhenNoBursaryExists() throws Exception {
        mockMvc.perform(get("/bursaries/99999").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    // Full update (PUT)

    @Test
    public void testThatFullUpdateBursaryReturnsUpdatedBursary() throws Exception {
        BursaryCategoryEntity category = saveCategory();
        BursaryListingEntity saved = saveBursary(category);

        Map<String, Object> body = TestDataUtil.createTestBursaryJsonA(category);
        body.put("bursaryName", "UPDATED");

        mockMvc.perform(put("/bursaries/" + saved.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(body)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.bursaryName").value("UPDATED"))
                .andExpect(jsonPath("$.bursaryCategoryId").value(category.getId()));
    }

    // Needs GlobalExceptionHandler: without it the service's
    // EntityNotFoundException is a 500.
    @Test
    public void testThatFullUpdateBursaryReturnsHttpStatus404WhenNoBursaryExists() throws Exception {
        String json = toJson(TestDataUtil.createTestBursaryJsonA(saveCategory()));

        mockMvc.perform(put("/bursaries/99999").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isNotFound());
    }
}
