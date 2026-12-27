package com.codenames.room_service.room.infrastructure.codeStrategy;

public interface RoomCodeGenerationStrategy {
    int CODE_LENGTH = 6;
    String generate();
}
