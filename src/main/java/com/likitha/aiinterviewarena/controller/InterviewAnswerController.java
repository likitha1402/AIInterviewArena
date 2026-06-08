package com.likitha.aiinterviewarena.controller;

import com.likitha.aiinterviewarena.dto.InterviewReport;
import com.likitha.aiinterviewarena.entity.InterviewAnswer;
import com.likitha.aiinterviewarena.repository.InterviewAnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.likitha.aiinterviewarena.service.InterviewEvaluationService;
import java.util.List;
import com.likitha.aiinterviewarena.dto.TopSessionReport;
import java.util.HashMap;
import java.util.Map;
import com.likitha.aiinterviewarena.repository.InterviewSessionRepository;
import com.likitha.aiinterviewarena.entity.InterviewSession;

@RestController
@RequestMapping("/answers")

public class InterviewAnswerController {
    @Autowired
    private InterviewEvaluationService evaluationService;

    @Autowired
    private InterviewAnswerRepository repository;

    @Autowired
    private InterviewSessionRepository sessionRepository;

    @PostMapping("/submit")
    public InterviewAnswer submitAnswer(
            @RequestBody InterviewAnswer answer) {

        return repository.save(answer);
    }

    @GetMapping("/all")
    public List<InterviewAnswer> getAllAnswers() {

        return repository.findAll();
    }
    @PostMapping("/evaluate/{id}")
    public String evaluateAnswer(@PathVariable Long id) {

        InterviewAnswer answer =
                repository.findById(id).orElse(null);

        if(answer == null) {
            return "Answer Not Found";
        }

        int score =
                evaluationService.evaluate(answer.getAnswer());

        answer.setScore(score);

        repository.save(answer);
        InterviewSession session =
                sessionRepository
                        .findById(answer.getSessionId())
                        .orElse(null);

        if(session != null) {

            List<InterviewAnswer> answers =
                    repository.findBySessionId(
                            answer.getSessionId());

            int totalScore = 0;

            for(InterviewAnswer a : answers) {
                totalScore += a.getScore();
            }

            session.setScore(totalScore);

            sessionRepository.save(session);
        }
        return "Score : " + score;
    }

    @GetMapping("/session/{sessionId}")
    public List<InterviewAnswer> getAnswersBySession(
            @PathVariable Long sessionId) {

        return repository.findBySessionId(sessionId);
    }

    @GetMapping("/score/{sessionId}")
    public String getTotalScore(@PathVariable Long sessionId) {

        List<InterviewAnswer> answers =
                repository.findBySessionId(sessionId);

        int totalScore =
                evaluationService.calculateTotalScore(answers);

        return "Total Score : " + totalScore;
    }

    @GetMapping("/report/{sessionId}")
    public InterviewReport getReport(
            @PathVariable Long sessionId) {

        List<InterviewAnswer> answers =
                repository.findBySessionId(sessionId);

        int totalScore =
                evaluationService.calculateTotalScore(answers);

        InterviewReport report = new InterviewReport();

        report.setSessionId(sessionId);
        report.setTotalScore(totalScore);
        report.setAnswersCount(answers.size());

        return report;
    }

    @GetMapping("/top-session")
    public TopSessionReport getTopSession() {

        List<InterviewAnswer> answers = repository.findAll();

        Map<Long, Integer> scores = new HashMap<>();

        for (InterviewAnswer answer : answers) {

            Long sessionId = answer.getSessionId();

            scores.put(
                    sessionId,
                    scores.getOrDefault(sessionId, 0)
                            + answer.getScore()
            );
        }

        Long topSessionId = null;
        int highestScore = 0;

        for (Map.Entry<Long, Integer> entry : scores.entrySet()) {

            if (entry.getValue() > highestScore) {

                highestScore = entry.getValue();
                topSessionId = entry.getKey();
            }
        }

        TopSessionReport report = new TopSessionReport();

        report.setSessionId(topSessionId);
        report.setTotalScore(highestScore);

        return report;
    }

}
