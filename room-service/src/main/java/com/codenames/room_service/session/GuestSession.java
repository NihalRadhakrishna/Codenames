package com.codenames.room_service.session;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public record GuestSession(UUID playerId, String displayName) implements Serializable {

    public GuestSession {
        Objects.requireNonNull(playerId, "Player ID is required");
        Objects.requireNonNull(displayName, "Display name is required");
    }
}
