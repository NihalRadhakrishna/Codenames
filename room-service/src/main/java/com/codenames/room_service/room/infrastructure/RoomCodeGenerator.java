package com.codenames.room_service.room.infrastructure;

import java.util.Map;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

import com.codenames.room_service.room.infrastructure.codeStrategy.RoomCodeGenerationStrategy;

@Component
@RequiredArgsConstructor
public class RoomCodeGenerator {
    private final Map<String,RoomCodeGenerationStrategy> strategies;
    private final RoomRepository roomRepository;

    private static final int MAX_ATTEMPTS = 10;
    public String generate(String strategyName) {
        RoomCodeGenerationStrategy strategy = strategies.get(strategyName);

        if(strategy == null) {
            throw new IllegalArgumentException("Invalid strategy");
        }

        for(int i = 0; i<MAX_ATTEMPTS; i++) {
            String code = strategy.generate();
            if(!roomRepository.existsByCode(code)) {
                return code;
            }
        }

        throw new RuntimeException("Failed to generate unique code");
    }
}
