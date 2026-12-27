package com.codenames.room_service.room.domain;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(
    name = "room_members",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_room_player",
            columnNames = { "room_id", "player_id" }
        )
    }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RoomMember {
    
    @Id
    @Column(name = "player_id", nullable = false, updatable = false)
    private UUID playerId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false, updatable = false)
    private Room room;

    @Column(nullable = false, length = 30)
    private String displayName;
    
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column()
    private Team team;

    @Column(nullable = false, updatable = false)
    private Instant joinedAt;

    @Column(nullable = false)
    private Instant lastSeenAt;

    public RoomMember(
        Room room,
        UUID playerId,
        String displayName,
        Instant joinedAt
    )
    {
        this.room = Objects.requireNonNull(room, "Room is required");
        this.playerId = Objects.requireNonNull(playerId, "Player ID is required");
        this.joinedAt = Objects.requireNonNull(joinedAt, "Joined at is required");

        if(displayName == null || displayName.isBlank() || displayName.length() > 30) {
            throw new IllegalArgumentException("Invalid display name");
        }

        this.displayName = displayName;
        this.lastSeenAt = joinedAt;
        this.role = Role.SPECTATOR;
        this.team = null;
    }

}

    
