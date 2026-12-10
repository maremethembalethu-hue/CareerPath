package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.QualificationEntity;

public class QualificationRepositoryIntegrationTests extends IntegrationTestBase {

    private final QualificationRepository underTest;

    @Autowired
    public QualificationRepositoryIntegrationTests(QualificationRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatQualificationCanBeCreatedAndRecalled() {
        QualificationEntity saved = underTest.save(TestDataUtil.createTestQualificationA());
        flushAndClear();

        Optional<QualificationEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getQualificationTitle()).isEqualTo("BSc Computer Science");
    }

    @Test
    public void testThatMultipleQualificationsCanBeCreatedAndRecalled() {
        underTest.save(TestDataUtil.createTestQualificationA());
        underTest.save(TestDataUtil.createTestQualificationB());
        underTest.save(TestDataUtil.createTestQualificationC());
        flushAndClear();

        Iterable<QualificationEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatQualificationCanBeUpdated() {
        QualificationEntity saved = underTest.save(TestDataUtil.createTestQualificationA());
        saved.setQualificationTitle("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<QualificationEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getQualificationTitle()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatQualificationCanBeDeleted() {
        QualificationEntity saved = underTest.save(TestDataUtil.createTestQualificationA());
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
