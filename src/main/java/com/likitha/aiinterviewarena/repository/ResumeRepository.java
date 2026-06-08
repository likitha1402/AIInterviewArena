package com.likitha.aiinterviewarena.repository;


import com.likitha.aiinterviewarena.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
