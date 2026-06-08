package com.likitha.aiinterviewarena.repository;

import com.likitha.aiinterviewarena.entity.InterviewSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewSessionRepository extends JpaRepository<InterviewSession, Long> {
}
