package com.codenames.room_service.session;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class GuestSessionService {
    
    private static final int MAX_DISPLAY_NAME_LENGTH = 30;

    public GuestSession createOrUpdate(HttpServletRequest request, String displayName) {
        String normalizedName = normalizeDisplayName(displayName);
        HttpSession session = request.getSession(true);

        GuestSession existing = readGuest(session);
        UUID playerId = existing != null ? existing.playerId() : UUID.randomUUID();

        GuestSession guest = new GuestSession(playerId, normalizedName);
        session.setAttribute(GuestAuthenticationFilter.SESSION_ATTRIBUTE, guest);

        return guest;
    }

    public Optional<GuestSession> getCurrent(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(readGuest(session));
    }

    public GuestSession requireCurrent(HttpServletRequest request) {
        return getCurrent(request)
            .orElseThrow(() -> new IllegalStateException("Guest session is required"));
    }
    
    public void invalidate(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }

    private String normalizeDisplayName(String displayName) {
        if(displayName == null || displayName.isBlank()) {
            throw new IllegalArgumentException("Display name is required");
        }

        String normalizedName = displayName.strip();

        if(normalizedName.length() > MAX_DISPLAY_NAME_LENGTH) {
            throw new IllegalArgumentException("Display name must be at most 30 characters");
        }

        return normalizedName;
    }

    private GuestSession readGuest(HttpSession session) {
        Object attribute = session.getAttribute(GuestAuthenticationFilter.SESSION_ATTRIBUTE);

        if(attribute instanceof GuestSession guest) {
            return guest;
        }

        return null;
    }
}
