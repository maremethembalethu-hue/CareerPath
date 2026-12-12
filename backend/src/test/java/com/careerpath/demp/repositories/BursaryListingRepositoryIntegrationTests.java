package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.BursaryCategoryEntity;
import com.careerpath.demp.domain.entities.BursaryListingEntity;

public class BursaryListingRepositoryIntegrationTests extends IntegrationTestBase {

    private final BursaryListingRepository underTest;
    private final BursaryCategoryRepository parentRepository;

    @Autowired
    public BursaryListingRepositoryIntegrationTests(BursaryListingRepository underTest,
            BursaryCategoryRepository parentRepository) {
        this.underTest = underTest;
        this.parentRepository = parentRepository;
    }

    // A BursaryListing points at a BursaryCategory row, so the BursaryCategory must
    // be saved first.
    private BursaryCategoryEntity saveParent() {
        return parentRepository.save(TestDataUtil.createTestBursaryCategoryA());
    }

    @Test
    public void testThatBursaryListingCanBeCreatedAndRecalled() {
        BursaryCategoryEntity parent = saveParent();
        BursaryListingEntity saved = underTest.save(TestDataUtil.createTestBursaryListingA(parent));
        flushAndClear();

        Optional<BursaryListingEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getBursaryName()).isEqualTo("Sasol STEM Bursary");
        assertThat(result.get().getBursaryCategory().getId()).isEqualTo(parent.getId());
    }

    @Test
    public void testThatMultipleBursaryListingsCanBeCreatedAndRecalled() {
        BursaryCategoryEntity parent = saveParent();
        underTest.save(TestDataUtil.createTestBursaryListingA(parent));
        underTest.save(TestDataUtil.createTestBursaryListingB(parent));
        underTest.save(TestDataUtil.createTestBursaryListingC(parent));
        flushAndClear();

        Iterable<BursaryListingEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatBursaryListingCanBeUpdated() {
        BursaryListingEntity saved = underTest.save(TestDataUtil.createTestBursaryListingA(saveParent()));
        saved.setBursaryName("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<BursaryListingEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getBursaryName()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatBursaryListingCanBeDeleted() {
        BursaryListingEntity saved = underTest.save(TestDataUtil.createTestBursaryListingA(saveParent()));
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
