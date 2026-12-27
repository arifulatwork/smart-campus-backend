package com.smartcampus.backend.repository;

import java.time.OffsetDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.smartcampus.backend.entity.EmailOtp;

import jakarta.persistence.LockModeType;

public interface EmailOtpRepository extends JpaRepository<EmailOtp, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<EmailOtp> findFirstByEmailOrderByCreatedAtDescIdDesc(
            String email);

    long countByEmailAndCreatedAtAfter(
            String email, OffsetDateTime time);

}