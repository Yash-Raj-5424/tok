package com.chat.tok.controller;


import com.chat.tok.domain.dto.SendMessageRequest;
import com.chat.tok.domain.dto.SendMessageResponse;
import com.chat.tok.domain.entity.Message;
import com.chat.tok.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
@Slf4j
public class MessageController {

    private final MessageService messageService;

    @PostMapping
    public ResponseEntity<?> sendMessage(@Valid @RequestBody SendMessageRequest req){
        return ResponseEntity.ok(messageService.sendMessage(req));
    }

    @GetMapping("/conversation/{user1Id}/{user2Id}")
    public ResponseEntity<?> getConversations(@PathVariable UUID user1Id, @PathVariable UUID user2Id){
        return ResponseEntity.ok(messageService.getConversation(user1Id, user2Id));
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "MessageController is up and running!";
    }
}
