package com.careercompass.backend.service;

import com.careercompass.backend.dto.CareerRequest;
import com.careercompass.backend.dto.QuestionRequest;
import com.careercompass.backend.entity.Career;
import com.careercompass.backend.entity.Question;
import com.careercompass.backend.repository.CareerRepository;
import com.careercompass.backend.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final QuestionRepository questionRepository;
    private final CareerRepository careerRepository;

    public AdminService(QuestionRepository questionRepository, CareerRepository careerRepository) {
        this.questionRepository = questionRepository;
        this.careerRepository = careerRepository;
    }

    public List<Question> getQuestions() {
        return questionRepository.findAll();
    }

    public List<Career> getCareers() {
        return careerRepository.findAll();
    }

    public Question saveQuestion(QuestionRequest request) {
        Question question = new Question();
        question.setId(request.getId().trim());
        question.setText(request.getText().trim());
        question.setCategory(request.getCategory().trim());
        return questionRepository.save(question);
    }

    public void deleteQuestion(String id) {
        questionRepository.deleteById(id);
    }

    public Career saveCareer(CareerRequest request) {
        Career career = new Career();
        career.setId(request.getId().trim());
        career.setName(request.getName().trim());
        career.setDescription(request.getDescription().trim());
        career.setBestFor(request.getBestFor().stream().map(String::trim).toList());
        career.setSkills(request.getSkills().stream().map(String::trim).toList());
        return careerRepository.save(career);
    }

    public void deleteCareer(String id) {
        careerRepository.deleteById(id);
    }
}
