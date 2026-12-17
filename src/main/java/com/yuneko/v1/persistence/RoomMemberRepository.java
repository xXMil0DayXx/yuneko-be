package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.RoomMember;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomMemberRepository extends JpaRepository<RoomMember, UUID> {
}