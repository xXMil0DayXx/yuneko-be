package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.FlashcardProgress;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlashcardProgressRepository extends JpaRepository<FlashcardProgress, UUID> {
}