package com.chat.tok.controller;

import com.chat.tok.domain.dto.ChatMessage;
import com.chat.tok.domain.dto.SendMessageRequest;
import com.chat.tok.domain.dto.SendMessageResponse;
import com.chat.tok.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat")
    public void sendMessage(ChatMessage message){

        SendMessageResponse res = messageService.sendMessage(
                new SendMessageRequest(
                        message.senderId(),
                        message.receiverId(),
                        message.content()
                )
        );

        messagingTemplate.convertAndSend(
                "/topic/messages/" + res.receiverId(),
                res
        );

        messagingTemplate.convertAndSend(
                "/topic/messages/" + res.senderId(),
                res
        );
    }

}
