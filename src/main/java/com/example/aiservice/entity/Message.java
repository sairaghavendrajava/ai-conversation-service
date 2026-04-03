package com.example.aiservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Message {

    @Id
    @GeneratedValue
    private Long id;

    private String userId;
    private String conversationId;
    private String requestId;

    private String message;
    private String response;

    private LocalDateTime timestamp;
}