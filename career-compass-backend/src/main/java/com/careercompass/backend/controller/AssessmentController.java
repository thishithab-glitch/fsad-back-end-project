package com.careercompass.backend.controller;

import com.careercompass.backend.dto.AssessmentResultResponse;
import com.careercompass.backend.dto.AssessmentSubmissionRequest;
import com.careercompass.backend.service.AssessmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assessments")
public class AssessmentController {

    private final AssessmentService assessmentService;

    public AssessmentController(AssessmentService assessmentService) {
        this.assessmentService = assessmentService;
    }

    @PostMapping("/submit")
    public AssessmentResultResponse submit(@Valid @RequestBody AssessmentSubmissionRequest request) {
        return assessmentService.submitAssessment(request);
    }

    @GetMapping("/latest/{userId}")
    public AssessmentResultResponse latest(@PathVariable Long userId) {
        return assessmentService.getLatestResult(userId);
    }
}
