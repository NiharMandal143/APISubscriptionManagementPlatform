package com.example.PlanMeter.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "api_usage_logs")
@Data
public class ApiUsageLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String endpoint;
    private LocalDateTime calledAt;

    @ManyToOne
    @JoinColumn(name = "pack_id")
    private SubscriptionPack subscriptionPack;
}