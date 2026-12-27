package com.codenames.room_service.room.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Version;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;

import java.time.Instant;
import java.util.UUID;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;


@Entity
@Table(name = "rooms")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 6, updatable = false)
    private String code;

    @Column(nullable = false)
    private UUID hostPlayerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomStatus status;

    @Version
    private Long version;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "room",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<RoomMember> members = new ArrayList<>();

    private static final int MAX_PLAYERS = 13;

    private Room(
        String code,
        UUID hostPlayerId,
        Instant createdAt
    )
    {
        this.code = code;
        this.hostPlayerId = hostPlayerId;
        this.createdAt = createdAt;
        this.status = RoomStatus.OPEN;
    }

    public int getPlayerCount() {
        return members.size();
    }
    
    public static Room create(
        String code,
        UUID hostPlayerId,
        Instant createdAt
    )
    {
        Objects.requireNonNull(hostPlayerId, "Host player ID is required");
        Objects.requireNonNull(createdAt, "Created at is required");

        if(code == null || !code.matches("[A-Z0-9]{6}")) {
            throw new IllegalArgumentException("Invalid room code");
        }

        return new Room(code, hostPlayerId, createdAt);
    }

    public RoomMember addMember(UUID playerId, String displayName, Instant joinedAt) {

        if(this.status != RoomStatus.OPEN) {
            throw new IllegalStateException("Cannot join room. Only host can add players.");
        }
        
        if(members.stream().anyMatch(m -> m.getPlayerId().equals(playerId))) {
            throw new IllegalArgumentException("Player already in room");
        }

        if(members.size() >= MAX_PLAYERS) {
            throw new IllegalArgumentException("Room is full");
        }

        RoomMember member = new RoomMember(this, playerId, displayName, joinedAt);
        members.add(member);
        return member;

    }
}
