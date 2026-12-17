package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Flashcard;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlashcardRepository extends JpaRepository<Flashcard, UUID> {
}