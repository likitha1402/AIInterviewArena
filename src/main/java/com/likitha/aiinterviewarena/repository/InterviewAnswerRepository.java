package com.likitha.aiinterviewarena.repository;

import com.likitha.aiinterviewarena.entity.InterviewAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InterviewAnswerRepository extends JpaRepository<InterviewAnswer, Long> {
    List<InterviewAnswer> findBySessionId(Long sessionId);
}
