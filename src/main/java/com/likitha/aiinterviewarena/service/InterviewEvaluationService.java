package com.likitha.aiinterviewarena.service;
import org.springframework.stereotype.Service;

import com.likitha.aiinterviewarena.entity.InterviewAnswer;
import java.util.List;
@Service
public class InterviewEvaluationService {
    public int evaluate(String answer) {

        if(answer.length() > 50)
            return 10;

        if(answer.length() > 20)
            return 5;

        return 2;
    }

    public int calculateTotalScore(List<InterviewAnswer> answers) {

        int total = 0;

        for (InterviewAnswer answer : answers) {
            total += answer.getScore();
        }

        return total;
    }

}
