package com.chat.tok.service;

import com.chat.tok.domain.dto.SendMessageRequest;
import com.chat.tok.domain.dto.SendMessageResponse;
import com.chat.tok.domain.entity.Message;
import com.chat.tok.domain.entity.User;
import com.chat.tok.exception.UserNotFoundException;
import com.chat.tok.repository.MessageRepository;
import com.chat.tok.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    private SendMessageResponse mapToResponse(Message message) {
        return new SendMessageResponse(
                message.getId().toString(),
                message.getSender().getId().toString(),
                message.getReceiver().getId().toString(),
                message.getContent(),
                message.getTimestamp()
        );
    }

    public SendMessageResponse sendMessage(SendMessageRequest req) {
        User sender = userRepository.findUserById(req.senderId())
                .orElseThrow(() -> new UserNotFoundException("Sender not found"));
        User receiver = userRepository.findUserById(req.receiverId())
                .orElseThrow(() -> new UserNotFoundException("Receiver not found"));

        return mapToResponse(messageRepository.save(Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(req.content())
                .build()));
    }

    public List<SendMessageResponse> getConversation(UUID user1Id, UUID user2Id) {
        return messageRepository.findConversation(user1Id, user2Id).stream()
                .map(this::mapToResponse)
                .toList();
    }
}
