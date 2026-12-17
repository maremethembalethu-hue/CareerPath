package com.careerpath.demp.domain.dto;

import java.util.List;

public record CareerPathwayDto(
        Long careerId,
        String careerName,
        String careerField,
        String suggestedSubjectsText,
        List<SubjectItem> subjects,
        List<BursaryItem> bursaries,
        int totalBursaries) {

    public record SubjectItem(String name, String group, boolean language) {
    }

    public record BursaryItem(Long id, String name, String category, String url) {
    }
}
