package com.chat.tok.domain.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

public record SendMessageResponse(
        String messageId,
        String senderId,
        String receiverId,
        String content,
        Instant timestamp
) {}
