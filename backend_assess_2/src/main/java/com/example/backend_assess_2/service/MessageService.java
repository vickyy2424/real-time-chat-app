package com.example.backend_assess_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend_assess_2.entity.Message;
import com.example.backend_assess_2.repository.MessageRepository;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    public Message createMessage(Message message) {
        return messageRepository.save(message);
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Message getMessageById(Long id) {
        return messageRepository.findById(id).orElse(null);
    }

    public Message updateMessage(
            Long id,
            Message updatedMessage
    ) {

        Message existingMessage =
                messageRepository.findById(id).orElse(null);

        if (existingMessage != null) {

            existingMessage.setMessageText(
                    updatedMessage.getMessageText()
            );

            existingMessage.setSentAt(
                    updatedMessage.getSentAt()
            );

            existingMessage.setSender(
                    updatedMessage.getSender()
            );

            existingMessage.setChat(
                    updatedMessage.getChat()
            );

            return messageRepository.save(existingMessage);
        }

        return null;
    }

    public String deleteMessage(Long id) {

        messageRepository.deleteById(id);

        return "Message Deleted Successfully";
    }
}