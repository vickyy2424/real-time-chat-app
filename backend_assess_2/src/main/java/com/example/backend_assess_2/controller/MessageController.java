package com.example.backend_assess_2.controller;

import com.example.backend_assess_2.entity.Message;
import com.example.backend_assess_2.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
@CrossOrigin("*")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping
    public Message createMessage(
            @RequestBody Message message
    ) {
        return messageService.createMessage(message);
    }

    @GetMapping
    public List<Message> getAllMessages() {
        return messageService.getAllMessages();
    }

    @GetMapping("/{id}")
    public Message getMessageById(
            @PathVariable Long id
    ) {
        return messageService.getMessageById(id);
    }

    @PutMapping("/{id}")
    public Message updateMessage(
            @PathVariable Long id,
            @RequestBody Message updatedMessage
    ) {
        return messageService.updateMessage(
                id,
                updatedMessage
        );
    }

    @DeleteMapping("/{id}")
    public String deleteMessage(
            @PathVariable Long id
    ) {
        return messageService.deleteMessage(id);
    }
}