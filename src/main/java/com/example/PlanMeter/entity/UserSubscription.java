package com.example.PlanMeter.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_subscriptions")
@Data
public class UserSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Unique identifier for the user
    @Column(unique = true, nullable = false)
    private String userId;

    // Generated API key used for API access
    @Column(unique = true, nullable = false)
    private String apiKey;

    // User's purchased subscription pack
    @ManyToOne
    @JoinColumn(name = "pack_id")
    private SubscriptionPack subscriptionPack;

    // Subscription purchase/start date
    private LocalDateTime purchaseDate;

    // Subscription expiry date
    private LocalDateTime expiryDate;
}