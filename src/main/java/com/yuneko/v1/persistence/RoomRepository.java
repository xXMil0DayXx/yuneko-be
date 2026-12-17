package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}