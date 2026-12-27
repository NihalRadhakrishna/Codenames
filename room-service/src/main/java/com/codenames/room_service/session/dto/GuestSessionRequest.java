package com.codenames.room_service.session.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GuestSessionRequest(
    @NotBlank(message = "Display name is required")
    @Size(max = 30, message = "Display name must be at most 30 characters")
    String displayName
) {
    
}
