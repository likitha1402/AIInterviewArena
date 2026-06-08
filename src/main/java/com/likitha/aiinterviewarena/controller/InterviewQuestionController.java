package com.likitha.aiinterviewarena.controller;

import com.likitha.aiinterviewarena.entity.InterviewQuestion;
import com.likitha.aiinterviewarena.repository.InterviewQuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")

public class InterviewQuestionController {


    @Autowired
    private InterviewQuestionRepository interviewQuestionRepository;

    @PostMapping("/add")
    public InterviewQuestion addQuestion(
            @RequestBody InterviewQuestion question) {

        return interviewQuestionRepository.save(question);
    }

    @GetMapping("/all")
    public List<InterviewQuestion> getAllQuestions() {

        return interviewQuestionRepository.findAll();
    }

    @GetMapping("/category/{category}")
    public List<InterviewQuestion> getQuestionsByCategory(
            @PathVariable String category) {

        return interviewQuestionRepository.findByCategory(category);
    }

}
