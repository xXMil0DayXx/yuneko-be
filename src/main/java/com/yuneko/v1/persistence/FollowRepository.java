package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Follow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FollowRepository extends JpaRepository<Follow, Long> {
}