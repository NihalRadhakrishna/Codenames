package com.codenames.room_service.room.api;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.HttpServletRequest;

import com.codenames.room_service.room.api.dto.RoomResponse;
import com.codenames.room_service.room.application.RoomService;
import com.codenames.room_service.session.GuestSessionService;
import com.codenames.room_service.session.GuestSession;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rooms")
public class RoomController {
    private final RoomService roomService;
    private final GuestSessionService guestSessionService;

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(HttpServletRequest request) {
        GuestSession guest = guestSessionService.requireCurrent(request);
        RoomResponse roomResponse = roomService.createRoom(guest.playerId(), guest.displayName());
        return ResponseEntity.ok(roomResponse);
    }

    @PostMapping("/{code}/join")
    public ResponseEntity<RoomResponse> joinRoom(@PathVariable String code, HttpServletRequest request) {
        GuestSession guest = guestSessionService.requireCurrent(request);
        RoomResponse roomResponse = roomService.joinRoom(guest.playerId(), guest.displayName(), code);
        return ResponseEntity.ok(roomResponse);
    }

    @GetMapping("/{code}")
    public ResponseEntity<RoomResponse> getRoom(@PathVariable String code) {
        return ResponseEntity.ok(roomService.getRoom(code));
    }

}