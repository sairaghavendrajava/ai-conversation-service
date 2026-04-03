package com.example.aiservice.service;

import com.example.aiservice.dto.*;
import com.example.aiservice.entity.Message;
import com.example.aiservice.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MessageService {

    private final MessageRepository repository;
    private final LLMClient llmClient;

    public MessageResponse process(MessageRequest request) {

        // Check duplicate request
        Optional<Message> existing = repository.findByRequestId(request.getRequestId());

        if (existing.isPresent()) {
            return new MessageResponse(existing.get().getResponse());
        }

        // Call AI
        String aiResponse = llmClient.callLLM(request.getMessage());

        // Save to DB
        Message msg = new Message();
        msg.setUserId(request.getUserId());
        msg.setConversationId(request.getConversationId());
        msg.setRequestId(request.getRequestId());
        msg.setMessage(request.getMessage());
        msg.setResponse(aiResponse);
        msg.setTimestamp(LocalDateTime.now());

        repository.save(msg);

        return new MessageResponse(aiResponse);
    }
}