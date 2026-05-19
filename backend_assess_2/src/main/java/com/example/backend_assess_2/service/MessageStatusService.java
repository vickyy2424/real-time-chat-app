package com.example.backend_assess_2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend_assess_2.entity.MessageStatus;
import com.example.backend_assess_2.repository.MessageStatusRepository;

@Service
public class MessageStatusService {

    @Autowired
    private MessageStatusRepository messageStatusRepository;

    public MessageStatus createMessageStatus(
            MessageStatus messageStatus
    ) {
        return messageStatusRepository.save(messageStatus);
    }

    public List<MessageStatus> getAllMessageStatus() {
        return messageStatusRepository.findAll();
    }

    public MessageStatus getMessageStatusById(Long id) {

        return messageStatusRepository
                .findById(id)
                .orElse(null);
    }

    public MessageStatus updateMessageStatus(
            Long id,
            MessageStatus updatedStatus
    ) {

        MessageStatus existingStatus =
                messageStatusRepository.findById(id).orElse(null);

        if (existingStatus != null) {

            existingStatus.setStatus(
                    updatedStatus.getStatus()
            );

            existingStatus.setMessage(
                    updatedStatus.getMessage()
            );

            existingStatus.setUser(
                    updatedStatus.getUser()
            );

            return messageStatusRepository.save(existingStatus);
        }

        return null;
    }

    public String deleteMessageStatus(Long id) {

        messageStatusRepository.deleteById(id);

        return "Message Status Deleted Successfully";
    }
}