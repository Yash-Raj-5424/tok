package com.chat.tok.controller;

import com.chat.tok.domain.dto.ChatMessage;
import com.chat.tok.domain.dto.SendMessageRequest;
import com.chat.tok.domain.dto.SendMessageResponse;
import com.chat.tok.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final MessageService messageService;

    @MessageMapping("/chat")
    @SendTo("/topic/messages")
    public SendMessageResponse sendMessage(ChatMessage message){
        return messageService.sendMessage(
                new SendMessageRequest(
                        message.senderId(),
                        message.receiverId(),
                        message.content()
                )
        );
    }

}
