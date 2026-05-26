package com.example.PlanMeter.repository;
import com.example.PlanMeter.entity.ApiUsageLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiUsageLogRepository extends JpaRepository<ApiUsageLog, Long> {

    long countByUserId(String userId);
}