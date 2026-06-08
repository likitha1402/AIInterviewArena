package com.likitha.aiinterviewarena.repository;

import com.likitha.aiinterviewarena.entity.InterviewQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewQuestionRepository  extends JpaRepository<InterviewQuestion, Long>{
    List<InterviewQuestion> findByCategory(String category);
    List<InterviewQuestion> findByResumeId(Long resumeId);
}
