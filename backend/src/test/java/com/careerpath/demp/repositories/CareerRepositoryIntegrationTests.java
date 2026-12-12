package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.CareerFieldEntity;
import com.careerpath.demp.domain.entities.CareerEntity;

public class CareerRepositoryIntegrationTests extends IntegrationTestBase {

    private final CareerRepository underTest;
    private final CareerFieldRepository parentRepository;

    @Autowired
    public CareerRepositoryIntegrationTests(CareerRepository underTest, CareerFieldRepository parentRepository) {
        this.underTest = underTest;
        this.parentRepository = parentRepository;
    }

    // A Career points at a CareerField row, so the CareerField must be saved first.
    private CareerFieldEntity saveParent() {
        return parentRepository.save(TestDataUtil.createTestCareerFieldA());
    }

    @Test
    public void testThatCareerCanBeCreatedAndRecalled() {
        CareerFieldEntity parent = saveParent();
        CareerEntity saved = underTest.save(TestDataUtil.createTestCareerA(parent));
        flushAndClear();

        Optional<CareerEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getCareerName()).isEqualTo("Software Developer");
        assertThat(result.get().getCareerField().getId()).isEqualTo(parent.getId());
    }

    @Test
    public void testThatMultipleCareersCanBeCreatedAndRecalled() {
        CareerFieldEntity parent = saveParent();
        underTest.save(TestDataUtil.createTestCareerA(parent));
        underTest.save(TestDataUtil.createTestCareerB(parent));
        underTest.save(TestDataUtil.createTestCareerC(parent));
        flushAndClear();

        Iterable<CareerEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatCareerCanBeUpdated() {
        CareerEntity saved = underTest.save(TestDataUtil.createTestCareerA(saveParent()));
        saved.setCareerName("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<CareerEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getCareerName()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatCareerCanBeDeleted() {
        CareerEntity saved = underTest.save(TestDataUtil.createTestCareerA(saveParent()));
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
