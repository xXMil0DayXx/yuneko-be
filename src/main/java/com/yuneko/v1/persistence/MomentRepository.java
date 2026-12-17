package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Moment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MomentRepository extends JpaRepository<Moment, Long> {
}