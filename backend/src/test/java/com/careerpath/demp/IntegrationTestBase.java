package com.careerpath.demp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import tools.jackson.databind.json.JsonMapper;

// Shared setup for every integration test: the "test" profile (H2), one cached
// Spring context, and a transaction per test that is rolled back afterwards

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public abstract class IntegrationTestBase {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected EntityManager entityManager;

    protected final JsonMapper jsonMapper = new JsonMapper();

    // Pushes pending changes to H2 and empties the cache, so the next
    // findById() really reads the row back from the database.
    protected void flushAndClear() {
        entityManager.flush();
        entityManager.clear();
    }

    protected String toJson(Object value) {
        return jsonMapper.writeValueAsString(value);
    }
}
