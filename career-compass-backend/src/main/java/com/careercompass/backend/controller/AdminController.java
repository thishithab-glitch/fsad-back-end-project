package com.careercompass.backend.controller;

import com.careercompass.backend.dto.CareerRequest;
import com.careercompass.backend.dto.CareerResponse;
import com.careercompass.backend.dto.QuestionRequest;
import com.careercompass.backend.entity.Question;
import com.careercompass.backend.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return adminService.getQuestions();
    }

    @PostMapping("/questions")
    public Question createQuestion(@Valid @RequestBody QuestionRequest request) {
        return adminService.saveQuestion(request);
    }

    @PutMapping("/questions/{id}")
    public Question updateQuestion(@PathVariable String id, @Valid @RequestBody QuestionRequest request) {
        request.setId(id);
        return adminService.saveQuestion(request);
    }

    @DeleteMapping("/questions/{id}")
    public void deleteQuestion(@PathVariable String id) {
        adminService.deleteQuestion(id);
    }

    @GetMapping("/careers")
    public List<CareerResponse> getCareers() {
        return adminService.getCareers().stream().map(CareerResponse::from).toList();
    }

    @PostMapping("/careers")
    public CareerResponse createCareer(@Valid @RequestBody CareerRequest request) {
        return CareerResponse.from(adminService.saveCareer(request));
    }

    @PutMapping("/careers/{id}")
    public CareerResponse updateCareer(@PathVariable String id, @Valid @RequestBody CareerRequest request) {
        request.setId(id);
        return CareerResponse.from(adminService.saveCareer(request));
    }

    @DeleteMapping("/careers/{id}")
    public void deleteCareer(@PathVariable String id) {
        adminService.deleteCareer(id);
    }
}
