package com.example.backend_assess_2.controller;

import com.example.backend_assess_2.entity.Chat;
import com.example.backend_assess_2.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chats")
@CrossOrigin("*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    
    @PostMapping
    public Chat createChat(@RequestBody Chat chat) {
        return chatService.createChat(chat);
    }

    @GetMapping
    public List<Chat> getAllChats() {
        return chatService.getAllChats();
    }

    @GetMapping("/{id}")
    public Chat getChatById(@PathVariable Long id) {
        return chatService.getChatById(id);
    }

    @PutMapping("/{id}")
    public Chat updateChat(
            @PathVariable Long id,
            @RequestBody Chat updatedChat
    ) {
        return chatService.updateChat(id, updatedChat);
    }

    
    @DeleteMapping("/{id}")
    public String deleteChat(@PathVariable Long id) {
        return chatService.deleteChat(id);
    }
}
