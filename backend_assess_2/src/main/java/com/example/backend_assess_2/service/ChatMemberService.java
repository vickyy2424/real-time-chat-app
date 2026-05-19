package com.example.backend_assess_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend_assess_2.entity.ChatMember;
import com.example.backend_assess_2.repository.ChatMemberRepository;

@Service
public class ChatMemberService {

    @Autowired
    private ChatMemberRepository chatMemberRepository;

    
    public ChatMember createChatMember(
            ChatMember chatMember
    ) {
        return chatMemberRepository.save(chatMember);
    }

    public List<ChatMember> getAllChatMembers() {
        return chatMemberRepository.findAll();
    }

    public ChatMember getChatMemberById(Long id) {
        return chatMemberRepository.findById(id).orElse(null);
    }

    public ChatMember updateChatMember(
            Long id,
            ChatMember updatedMember
    ) {

        ChatMember existingMember =
                chatMemberRepository.findById(id).orElse(null);

        if (existingMember != null) {

            existingMember.setRole(
                    updatedMember.getRole()
            );

            existingMember.setUser(
                    updatedMember.getUser()
            );

            existingMember.setChat(
                    updatedMember.getChat()
            );

            return chatMemberRepository.save(existingMember);
        }

        return null;
    }

    public String deleteChatMember(Long id) {

        chatMemberRepository.deleteById(id);

        return "Chat Member Deleted Successfully";
    }
}