package com.example.backend_assess_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend_assess_2.entity.Chat;
import com.example.backend_assess_2.repository.ChatRepository;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    public Chat createChat(Chat chat) {
        return chatRepository.save(chat);
    }

    public List<Chat> getAllChats() {
        return chatRepository.findAll();
    }

    public Chat getChatById(Long id) {
        return chatRepository.findById(id).orElse(null);
    }

    public Chat updateChat(Long id, Chat updatedChat) {

        Chat existingChat =
                chatRepository.findById(id).orElse(null);

        if (existingChat != null) {

            existingChat.setChatName(
                    updatedChat.getChatName()
            );

            existingChat.setChatType(
                    updatedChat.getChatType()
            );

            return chatRepository.save(existingChat);
        }

        return null;
    }

    public String deleteChat(Long id) {

        chatRepository.deleteById(id);

        return "Chat Deleted Successfully";
    }
}