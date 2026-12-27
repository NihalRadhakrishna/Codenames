package com.codenames.room_service.session.dto;

import java.util.UUID;

public record GuestSessionResponse(
    UUID playerId,
    String displayName
) {

}
