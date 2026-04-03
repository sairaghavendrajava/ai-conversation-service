package com.example.aiservice.repository;

import com.example.aiservice.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MessageRepository extends JpaRepository<Message, Long> {

    Optional<Message> findByRequestId(String requestId);
}