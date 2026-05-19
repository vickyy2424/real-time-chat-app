package com.example.backend_assess_2.controller;

import com.example.backend_assess_2.entity.ChatMember;
import com.example.backend_assess_2.service.ChatMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat-members")
@CrossOrigin("*")
public class ChatMemberController {

    @Autowired
    private ChatMemberService chatMemberService;

    @PostMapping
    public ChatMember createChatMember(
            @RequestBody ChatMember chatMember
    ) {
        return chatMemberService.createChatMember(chatMember);
    }

    @GetMapping
    public List<ChatMember> getAllChatMembers() {
        return chatMemberService.getAllChatMembers();
    }

    @GetMapping("/{id}")
    public ChatMember getChatMemberById(
            @PathVariable Long id
    ) {
        return chatMemberService.getChatMemberById(id);
    }

    @PutMapping("/{id}")
    public ChatMember updateChatMember(
            @PathVariable Long id,
            @RequestBody ChatMember updatedMember
    ) {
        return chatMemberService.updateChatMember(
                id,
                updatedMember
        );
    }

    @DeleteMapping("/{id}")
    public String deleteChatMember(
            @PathVariable Long id
    ) {
        return chatMemberService.deleteChatMember(id);
    }
}