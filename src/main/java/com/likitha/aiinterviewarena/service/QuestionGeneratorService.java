package com.likitha.aiinterviewarena.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import com.likitha.aiinterviewarena.entity.InterviewQuestion;
import com.likitha.aiinterviewarena.repository.InterviewQuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class QuestionGeneratorService {

    @Autowired
    private InterviewQuestionRepository questionRepository;

    public List<String> generateQuestions(String skills) {

        List<String> questions = new ArrayList<>();

        if(skills.contains("Java")) {
            questions.add("What is JVM?");
            questions.add("Difference between JDK and JRE?");
        }

        if(skills.contains("Spring Boot")) {
            questions.add("What is Dependency Injection?");
            questions.add("What is Spring Boot?");
        }

        if(skills.contains("MySQL")) {
            questions.add("What is Primary Key?");
            questions.add("Difference between DELETE and TRUNCATE?");
        }

        return questions;
    }

    public void saveQuestions(
            List<String> questions,
            Long resumeId) {

        System.out.println("Questions Count = " + questions.size());
        System.out.println("Resume ID = " + resumeId);

        for(String questionText : questions) {

            InterviewQuestion question =
                    new InterviewQuestion();

            question.setQuestion(questionText);
            question.setResumeId(resumeId);

            InterviewQuestion saved =
                    questionRepository.save(question);

            System.out.println("Saved Question ID = "
                    + saved.getId());
        }
   }

}
