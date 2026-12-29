package com.codenames.room_service.room.api;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.annotation.DestinationVariable;
import org.springframework.stereotype.Controller;


@Controller
public class RoomRealTimeController {
    
    @MessageMapping("/rooms/{code}/cursor")
    @SendTo("/topic/rooms/{code}")
    public CursorMessage cursor(@DestinationVariable String code, CursorMessage message) {
        return message;
    }
}
