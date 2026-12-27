package com.codenames.room_service.room.api.dto;

import java.util.UUID;

import com.codenames.room_service.room.domain.Team;
import com.codenames.room_service.room.domain.Role;

public record RoomMemberResponse(
    UUID playerId,
    String displayName,
    Team team,
    Role role
) {
    
}
