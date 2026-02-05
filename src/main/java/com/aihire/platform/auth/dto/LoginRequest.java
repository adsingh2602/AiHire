package com.aihire.platform.auth.dto;

public record LoginRequest(
        String email,
        String password
) {}
