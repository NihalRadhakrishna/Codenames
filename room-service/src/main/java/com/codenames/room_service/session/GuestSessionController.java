package com.codenames.room_service.session;

import com.codenames.room_service.session.dto.GuestSessionRequest;
import com.codenames.room_service.session.dto.GuestSessionResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;  

@RestController
@RequestMapping("/api/v1/session")
@RequiredArgsConstructor
public class GuestSessionController {
    
    private final GuestSessionService guestSessionService;

    @GetMapping
    public ResponseEntity<GuestSessionResponse> getCurrentSession(HttpServletRequest request) {
        return guestSessionService.getCurrent(request)
            .map(session -> ResponseEntity.ok(
                new GuestSessionResponse(session.playerId(), session.displayName())
            ))
            .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    @PostMapping
    public ResponseEntity<GuestSessionResponse> createOrUpdateSession(HttpServletRequest request, @RequestBody @Valid GuestSessionRequest requestBody) {
        GuestSession session = guestSessionService.createOrUpdate(request, requestBody.displayName());
        GuestSessionResponse response = new GuestSessionResponse(session.playerId(), session.displayName());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteSession(HttpServletRequest request) {
        guestSessionService.invalidate(request);
        return ResponseEntity.noContent().build();
    }


}
