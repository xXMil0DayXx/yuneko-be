package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.FlashcardProgress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlashcardProgressRepository extends JpaRepository<FlashcardProgress, Long> {
}