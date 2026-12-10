package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.BursaryCategoryEntity;

public class BursaryCategoryRepositoryIntegrationTests extends IntegrationTestBase {

    private final BursaryCategoryRepository underTest;

    @Autowired
    public BursaryCategoryRepositoryIntegrationTests(BursaryCategoryRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatBursaryCategoryCanBeCreatedAndRecalled() {
        BursaryCategoryEntity saved = underTest.save(TestDataUtil.createTestBursaryCategoryA());
        flushAndClear();

        Optional<BursaryCategoryEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getCategoryName()).isEqualTo("STEM");
    }

    @Test
    public void testThatMultipleBursaryCategorysCanBeCreatedAndRecalled() {
        underTest.save(TestDataUtil.createTestBursaryCategoryA());
        underTest.save(TestDataUtil.createTestBursaryCategoryB());
        underTest.save(TestDataUtil.createTestBursaryCategoryC());
        flushAndClear();

        Iterable<BursaryCategoryEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatBursaryCategoryCanBeUpdated() {
        BursaryCategoryEntity saved = underTest.save(TestDataUtil.createTestBursaryCategoryA());
        saved.setCategoryName("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<BursaryCategoryEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getCategoryName()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatBursaryCategoryCanBeDeleted() {
        BursaryCategoryEntity saved = underTest.save(TestDataUtil.createTestBursaryCategoryA());
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
