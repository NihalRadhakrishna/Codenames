package com.codenames.room_service.room.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import java.util.UUID;
import com.codenames.room_service.room.domain.Room;


public interface RoomRepository extends JpaRepository<Room, UUID> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Room> findForUpdateByCode(String code);

    Optional<Room> findByCode(String code);

    Boolean existsByCode(String code);

    Optional<Room> findByMembers_PlayerId(UUID playerId);

    Boolean existsByMembers_PlayerId(UUID playerId);
}
