package com.chat.tok.domain.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SendMessageRequest(
        @NotNull UUID senderId,
        @NotNull UUID receiverId,
        @NotNull String content
) {}
