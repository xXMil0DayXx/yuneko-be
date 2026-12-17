package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LanguageRepository extends JpaRepository<Language, Long> {
}