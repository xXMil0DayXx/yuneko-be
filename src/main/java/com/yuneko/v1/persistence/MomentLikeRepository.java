package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.MomentLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MomentLikeRepository extends JpaRepository<MomentLike, Long> {
}