package com.careerpath.demp.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.careerpath.demp.IntegrationTestBase;
import com.careerpath.demp.TestDataUtil;
import com.careerpath.demp.domain.entities.SubjectEntity;

public class SubjectRepositoryIntegrationTests extends IntegrationTestBase {

    private final SubjectRepository underTest;

    @Autowired
    public SubjectRepositoryIntegrationTests(SubjectRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatSubjectCanBeCreatedAndRecalled() {
        SubjectEntity saved = underTest.save(TestDataUtil.createTestSubjectA());
        flushAndClear();

        Optional<SubjectEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getSubjectName()).isEqualTo("Mathematics");
    }

    @Test
    public void testThatMultipleSubjectsCanBeCreatedAndRecalled() {
        underTest.save(TestDataUtil.createTestSubjectA());
        underTest.save(TestDataUtil.createTestSubjectB());
        underTest.save(TestDataUtil.createTestSubjectC());
        flushAndClear();

        Iterable<SubjectEntity> result = underTest.findAll();

        assertThat(result).hasSize(3);
    }

    @Test
    public void testThatSubjectCanBeUpdated() {
        SubjectEntity saved = underTest.save(TestDataUtil.createTestSubjectA());
        saved.setSubjectName("UPDATED");
        underTest.save(saved);
        flushAndClear();

        Optional<SubjectEntity> result = underTest.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getSubjectName()).isEqualTo("UPDATED");
    }

    @Test
    public void testThatSubjectCanBeDeleted() {
        SubjectEntity saved = underTest.save(TestDataUtil.createTestSubjectA());
        flushAndClear();

        underTest.deleteById(saved.getId());
        flushAndClear();

        assertThat(underTest.findById(saved.getId())).isEmpty();
    }
}
