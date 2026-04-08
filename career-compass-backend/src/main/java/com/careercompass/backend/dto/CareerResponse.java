package com.careercompass.backend.dto;

import com.careercompass.backend.entity.Career;

import java.util.List;

public record CareerResponse(
        String id,
        String name,
        List<String> bestFor,
        String description,
        List<String> skills
) {

    public static CareerResponse from(Career career) {
        return new CareerResponse(
                career.getId(),
                career.getName(),
                career.getBestFor(),
                career.getDescription(),
                career.getSkills()
        );
    }
}
