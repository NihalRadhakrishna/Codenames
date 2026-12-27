package com.codenames.room_service.room.infrastructure.codeStrategy;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component("numeric")
public class NumericCodeStrategy implements RoomCodeGenerationStrategy {
    private final SecureRandom random = new SecureRandom();

    @Override
    public String generate() {
        StringBuilder code = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }
}
