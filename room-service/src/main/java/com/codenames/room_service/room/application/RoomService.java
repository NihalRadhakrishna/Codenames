package com.codenames.room_service.room.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import com.codenames.room_service.room.domain.Room;
import com.codenames.room_service.room.infrastructure.RoomRepository;
import com.codenames.room_service.room.infrastructure.RoomCodeGenerator;
import com.codenames.room_service.room.api.dto.RoomResponse;
import com.codenames.room_service.room.api.dto.RoomMemberResponse;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final RoomCodeGenerator roomCodeGenerator;

    @Transactional
    public RoomResponse createRoom(UUID hostPlayerId, String displayName) {
        if(isPlayerInRoom(hostPlayerId)) {
            throw new IllegalArgumentException("Player is already in a room");
        }
        String code = roomCodeGenerator.generate("alphaNumeric");
        Instant now = Instant.now();
        Room room = Room.create(code, hostPlayerId, now);
        room.addMember(hostPlayerId, displayName, now);
        return toResponse(roomRepository.save(room));
    }

    @Transactional
    public RoomResponse joinRoom(UUID playerId, String displayName, String code) {
        Room room = roomRepository.findForUpdateByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));
        
        if(isPlayerInRoom(playerId)) {
            throw new IllegalArgumentException("Player is already in a room");
        }
        
        room.addMember(playerId, displayName, Instant.now());
        return toResponse(roomRepository.save(room));
    }

    public boolean isPlayerInRoom(UUID playerId) {
        return roomRepository.existsByMembers_PlayerId(playerId);
    }

    @Transactional(readOnly = true)
    public RoomResponse getRoom(String code) {
        Room room = roomRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));
        return toResponse(room);
    }

    
    private RoomResponse toResponse(Room room) {
        return new RoomResponse(
            room.getCode(),
            room.getHostPlayerId(),
            room.getMembers().stream()
                .map(member -> new RoomMemberResponse(member.getPlayerId(), member.getDisplayName(), member.getTeam(), member.getRole()))
                .toList(),
            room.getStatus()
        );
    }

}
