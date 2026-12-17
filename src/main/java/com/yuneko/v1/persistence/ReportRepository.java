package com.yuneko.v1.persistence;

import com.yuneko.v1.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
}