package com.example.backend_assess_2.controller;

import com.example.backend_assess_2.entity.MessageStatus;
import com.example.backend_assess_2.service.MessageStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/message-status")
@CrossOrigin("*")
public class MessageStatusController {

    @Autowired
    private MessageStatusService messageStatusService;

    @PostMapping
    public MessageStatus createMessageStatus(
            @RequestBody MessageStatus messageStatus
    ) {
        return messageStatusService.createMessageStatus(
                messageStatus
        );
    }

    @GetMapping
    public List<MessageStatus> getAllMessageStatus() {
        return messageStatusService.getAllMessageStatus();
    }

    @GetMapping("/{id}")
    public MessageStatus getMessageStatusById(
            @PathVariable Long id
    ) {
        return messageStatusService.getMessageStatusById(id);
    }

    @PutMapping("/{id}")
    public MessageStatus updateMessageStatus(
            @PathVariable Long id,
            @RequestBody MessageStatus updatedStatus
    ) {
        return messageStatusService.updateMessageStatus(
                id,
                updatedStatus
        );
    }

    @DeleteMapping("/{id}")
    public String deleteMessageStatus(
            @PathVariable Long id
    ) {
        return messageStatusService.deleteMessageStatus(id);
    }
}