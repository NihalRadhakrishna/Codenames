package com.codenames.room_service.room.infrastructure.codeStrategy;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component("alphaNumeric")
public class AlphaNumericCodeStrategy implements RoomCodeGenerationStrategy {

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final SecureRandom random = new SecureRandom();
   
        

    @Override
    public String generate() {
        StringBuilder code = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return code.toString();
    }
}
