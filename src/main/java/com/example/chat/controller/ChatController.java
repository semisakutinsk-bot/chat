package com.example.chat.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class itChatController {

    // просто проверка что сервер жив
    @GetMapping("/test")
    public String test() {
        return "Chat server is running!";
    }
}