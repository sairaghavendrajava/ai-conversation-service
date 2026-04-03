package com.example.aiservice.controller;

import com.example.aiservice.dto.MessageRequest;
import com.example.aiservice.dto.MessageResponse;
import com.example.aiservice.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService service;

    @PostMapping
    public MessageResponse send(@Valid @RequestBody MessageRequest request) {
        return service.process(request);
    }
}