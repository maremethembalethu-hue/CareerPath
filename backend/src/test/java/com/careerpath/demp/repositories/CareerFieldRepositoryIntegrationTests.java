package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.CareerFieldEntity;

public class CareerFieldRepositoryIntegrationTests extends IntegrationTestBase {

    private final CareerFieldRepository underTest;

    @Autowired
    public CareerFieldRepositoryIntegrationTests(CareerFieldRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatCareerFieldCanBeCreatedAndRecalled() {
        CareerFieldEntity saved = underTest.save(TestDataUtil.createTestCareerFieldA());
        flushAndClear();

        Optional<CareerFieldEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Information Technology");
    }

    @Test
    public void testThatMultipleCareerFieldsCanBeCreatedAndRecalled() {
        underTest.save(TestDataUtil.createTestCareerFieldA());
        underTest.save(TestDataUtil.createTestCareerFieldB());
        underTest.save(TestDataUtil.createTestCareerFieldC());
        flushAndClear();

        Iterable<CareerFieldEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatCareerFieldCanBeUpdated() {
        CareerFieldEntity saved = underTest.save(TestDataUtil.createTestCareerFieldA());
        saved.setName("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<CareerFieldEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatCareerFieldCanBeDeleted() {
        CareerFieldEntity saved = underTest.save(TestDataUtil.createTestCareerFieldA());
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
