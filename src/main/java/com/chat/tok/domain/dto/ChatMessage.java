package com.chat.tok.domain.dto;

import java.util.UUID;

public record ChatMessage(
        UUID senderId,
        UUID receiverId,
        String content
) {}
