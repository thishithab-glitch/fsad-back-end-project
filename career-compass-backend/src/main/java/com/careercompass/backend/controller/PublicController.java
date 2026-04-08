package com.careercompass.backend.controller;

import com.careercompass.backend.dto.CareerResponse;
import com.careercompass.backend.entity.Question;
import com.careercompass.backend.repository.CareerRepository;
import com.careercompass.backend.repository.QuestionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PublicController {

    private final QuestionRepository questionRepository;
    private final CareerRepository careerRepository;

    public PublicController(QuestionRepository questionRepository, CareerRepository careerRepository) {
        this.questionRepository = questionRepository;
        this.careerRepository = careerRepository;
    }

    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return questionRepository.findAll();
    }

    @GetMapping("/careers")
    public List<CareerResponse> getCareers() {
        return careerRepository.findAll().stream().map(CareerResponse::from).toList();
    }
}
