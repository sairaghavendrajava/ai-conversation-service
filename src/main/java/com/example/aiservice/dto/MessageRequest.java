package com.example.aiservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MessageRequest {

    @NotBlank(message = "userId cannot be empty")
    private String userId;

    @NotBlank(message = "conversationId cannot be empty")
    private String conversationId;

    @NotBlank(message = "message cannot be empty")
    private String message;

    @NotBlank(message = "requestId cannot be empty")
    private String requestId;
}