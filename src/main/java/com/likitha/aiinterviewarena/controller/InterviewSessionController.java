package com.likitha.aiinterviewarena.controller;

import com.likitha.aiinterviewarena.entity.InterviewSession;
import com.likitha.aiinterviewarena.repository.InterviewSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.likitha.aiinterviewarena.repository.InterviewQuestionRepository;
import com.likitha.aiinterviewarena.entity.InterviewQuestion;
import java.util.List;
import com.likitha.aiinterviewarena.dto.FinalResult;
import com.likitha.aiinterviewarena.repository.InterviewAnswerRepository;
import com.likitha.aiinterviewarena.entity.InterviewAnswer;

@RestController
@RequestMapping("/session")
public class InterviewSessionController {

    @Autowired
    private InterviewSessionRepository repository;

    @Autowired
    private InterviewQuestionRepository questionRepository;

    @Autowired
    private InterviewAnswerRepository answerRepository;

    @PostMapping("/start")
    public InterviewSession startSession(
            @RequestBody InterviewSession session) {

        return repository.save(session);
    }

    @GetMapping("/all")
    public List<InterviewSession> getAllSessions() {

        return repository.findAll();
    }
    @GetMapping("/start/{sessionId}")
    public List<InterviewQuestion> startInterview(
            @PathVariable Long sessionId) {

        InterviewSession session =
                repository.findById(sessionId).orElse(null);

        if(session == null) {
            return List.of();
        }

        return questionRepository
                .findByResumeId(
                        session.getResumeId());
    }

    @GetMapping("/result/{sessionId}")
    public FinalResult getResult(
            @PathVariable Long sessionId) {

        List<InterviewAnswer> answers =
                answerRepository.findBySessionId(sessionId);

        int totalScore = 0;

        for(InterviewAnswer answer : answers) {
            totalScore += answer.getScore();
        }

        FinalResult result = new FinalResult();

        result.setSessionId(sessionId);
        result.setTotalScore(totalScore);

        if(totalScore >= 20) {
            result.setResult("PASS");
        } else {
            result.setResult("FAIL");
        }

        return result;
    }

}
