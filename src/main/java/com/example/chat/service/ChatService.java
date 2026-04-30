package com.example.chat.service;

import com.example.chat.entity.ChatMessageEntity;
import com.example.chat.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatService {

    private final ChatMessageRepository repository;

    public ChatService(ChatMessageRepository repository) {
        this.repository = repository;
    }

    public ChatMessageEntity save(ChatMessageEntity msg) {
        msg.setTimestamp(LocalDateTime.now());
        return repository.save(msg);
    }
}