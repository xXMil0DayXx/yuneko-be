package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.UserLanguage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserLanguageRepository extends JpaRepository<UserLanguage, Long> {
}