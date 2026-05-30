package com.chat.tok.domain.dto;

public record LoginRequest(
        String email,
        String password
) {}
