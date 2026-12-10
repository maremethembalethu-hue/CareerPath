package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.InstitutionEntity;

public class InstitutionRepositoryIntegrationTests extends IntegrationTestBase {

    private final InstitutionRepository underTest;

    @Autowired
    public InstitutionRepositoryIntegrationTests(InstitutionRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatInstitutionCanBeCreatedAndRecalled() {
        InstitutionEntity saved = underTest.save(TestDataUtil.createTestInstitutionA());
        flushAndClear();

        Optional<InstitutionEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getInstitutionName()).isEqualTo("University of Pretoria");
    }

    @Test
    public void testThatMultipleInstitutionsCanBeCreatedAndRecalled() {
        underTest.save(TestDataUtil.createTestInstitutionA());
        underTest.save(TestDataUtil.createTestInstitutionB());
        underTest.save(TestDataUtil.createTestInstitutionC());
        flushAndClear();

        Iterable<InstitutionEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatInstitutionCanBeUpdated() {
        InstitutionEntity saved = underTest.save(TestDataUtil.createTestInstitutionA());
        saved.setInstitutionName("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<InstitutionEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getInstitutionName()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatInstitutionCanBeDeleted() {
        InstitutionEntity saved = underTest.save(TestDataUtil.createTestInstitutionA());
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
