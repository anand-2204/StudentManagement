package com.StudentManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.StudentManagement.entity.Refresh_tokens;

public interface RefreshTokenRepository extends JpaRepository<Refresh_tokens, Long> {

    Refresh_tokens findByToken(String token);
}