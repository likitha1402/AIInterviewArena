package com.likitha.aiinterviewarena.repository;


import com.likitha.aiinterviewarena.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, Long> {
    User findByEmail(String email);
}
