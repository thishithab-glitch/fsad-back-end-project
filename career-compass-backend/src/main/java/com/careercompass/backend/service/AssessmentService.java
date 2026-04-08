package com.careercompass.backend.service;

import com.careercompass.backend.dto.AssessmentResultResponse;
import com.careercompass.backend.dto.AssessmentSubmissionRequest;
import com.careercompass.backend.dto.CareerResponse;
import com.careercompass.backend.dto.ScoreResponse;
import com.careercompass.backend.entity.AssessmentAnswer;
import com.careercompass.backend.entity.AssessmentAttempt;
import com.careercompass.backend.entity.AssessmentRecommendation;
import com.careercompass.backend.entity.Career;
import com.careercompass.backend.entity.CategoryScore;
import com.careercompass.backend.entity.Question;
import com.careercompass.backend.entity.User;
import com.careercompass.backend.repository.AssessmentAttemptRepository;
import com.careercompass.backend.repository.CareerRepository;
import com.careercompass.backend.repository.QuestionRepository;
import com.careercompass.backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AssessmentService {

    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final CareerRepository careerRepository;
    private final AssessmentAttemptRepository assessmentAttemptRepository;

    public AssessmentService(
            UserRepository userRepository,
            QuestionRepository questionRepository,
            CareerRepository careerRepository,
            AssessmentAttemptRepository assessmentAttemptRepository
    ) {
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.careerRepository = careerRepository;
        this.assessmentAttemptRepository = assessmentAttemptRepository;
    }

    @Transactional
    public AssessmentResultResponse submitAssessment(AssessmentSubmissionRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found."));

        List<Question> questions = questionRepository.findAll();
        Map<String, Question> questionMap = questions.stream()
                .collect(Collectors.toMap(Question::getId, question -> question));

        if (!request.getAnswers().keySet().containsAll(questionMap.keySet())) {
            throw new IllegalArgumentException("All questions must be answered before submission.");
        }

        AssessmentAttempt attempt = new AssessmentAttempt();
        attempt.setUser(user);
        attempt.setSubmittedAt(LocalDateTime.now());

        Map<String, Integer> categoryTotals = new HashMap<>();
        Map<String, Integer> categoryCounts = new HashMap<>();

        request.getAnswers().forEach((questionId, value) -> {
            Question question = questionMap.get(questionId);
            if (question == null) {
                throw new IllegalArgumentException("Unknown question id: " + questionId);
            }
            if (value == null || value < 1 || value > 5) {
                throw new IllegalArgumentException("Answer values must be between 1 and 5.");
            }

            AssessmentAnswer answer = new AssessmentAnswer();
            answer.setAttempt(attempt);
            answer.setQuestion(question);
            answer.setSelectedValue(value);
            attempt.getAnswers().add(answer);

            categoryTotals.merge(question.getCategory(), value, Integer::sum);
            categoryCounts.merge(question.getCategory(), 1, Integer::sum);
        });

        List<ScoreResponse> scoreResponses = new ArrayList<>();
        categoryTotals.forEach((category, total) -> {
            int count = categoryCounts.getOrDefault(category, 1);
            int percent = (int) Math.round((total / (double) count) / 5.0 * 100);

            CategoryScore score = new CategoryScore();
            score.setAttempt(attempt);
            score.setCategory(category);
            score.setScorePercent(percent);
            attempt.getScores().add(score);

            scoreResponses.add(new ScoreResponse(category, percent));
        });

        List<String> topCategories = scoreResponses.stream()
                .sorted(Comparator.comparing(ScoreResponse::score).reversed())
                .limit(2)
                .map(ScoreResponse::category)
                .toList();

        List<Career> matchedCareers = careerRepository.findAll().stream()
                .filter(career -> career.getBestFor().stream().anyMatch(topCategories::contains))
                .toList();

        for (Career career : matchedCareers) {
            AssessmentRecommendation recommendation = new AssessmentRecommendation();
            recommendation.setAttempt(attempt);
            recommendation.setCareer(career);
            attempt.getRecommendations().add(recommendation);
        }

        AssessmentAttempt saved = assessmentAttemptRepository.save(attempt);

        return new AssessmentResultResponse(
                saved.getId(),
                user.getId(),
                saved.getSubmittedAt(),
                scoreResponses.stream().sorted(Comparator.comparing(ScoreResponse::category)).toList(),
                matchedCareers.stream().map(CareerResponse::from).toList()
        );
    }

    @Transactional
    public AssessmentResultResponse getLatestResult(Long userId) {
        AssessmentAttempt attempt = assessmentAttemptRepository.findTopByUserIdOrderBySubmittedAtDesc(userId)
                .orElseThrow(() -> new IllegalArgumentException("No assessment result found for this user."));

        List<ScoreResponse> scores = attempt.getScores().stream()
                .map(score -> new ScoreResponse(score.getCategory(), score.getScorePercent()))
                .sorted(Comparator.comparing(ScoreResponse::category))
                .toList();

        List<CareerResponse> careers = attempt.getRecommendations().stream()
                .map(recommendation -> CareerResponse.from(recommendation.getCareer()))
                .toList();

        return new AssessmentResultResponse(
                attempt.getId(),
                attempt.getUser().getId(),
                attempt.getSubmittedAt(),
                scores,
                careers
        );
    }
}
