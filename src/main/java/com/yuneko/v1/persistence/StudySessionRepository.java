package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.StudySession;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudySessionRepository extends JpaRepository<StudySession, UUID> {
}