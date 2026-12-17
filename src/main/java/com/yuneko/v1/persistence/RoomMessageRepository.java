package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.RoomMessage;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomMessageRepository extends JpaRepository<RoomMessage, UUID> {
}