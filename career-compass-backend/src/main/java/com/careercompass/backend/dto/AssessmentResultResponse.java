package com.careercompass.backend.dto;

import java.time.LocalDateTime;
import java.util.List;

public record AssessmentResultResponse(
        Long attemptId,
        Long userId,
        LocalDateTime submittedAt,
        List<ScoreResponse> scores,
        List<CareerResponse> recommendedCareers
) {
}
