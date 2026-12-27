package com.codenames.room_service.room.api.dto;

import java.util.UUID;
import java.util.List;

import com.codenames.room_service.room.domain.RoomStatus;

public record RoomResponse(
    
    String code,
    UUID hostPlayerId,
    List<RoomMemberResponse> members,
    RoomStatus status
) {
    
    
}
