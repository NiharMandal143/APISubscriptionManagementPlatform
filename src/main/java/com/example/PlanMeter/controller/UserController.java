package com.example.PlanMeter.controller;


import com.example.PlanMeter.entity.SubscriptionPack;
import com.example.PlanMeter.entity.UserSubscription;
import com.example.PlanMeter.repository.SubscriptionPackRepository;
import com.example.PlanMeter.repository.UserSubscriptionRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    private final SubscriptionPackRepository packRepository;
    private final UserSubscriptionRepository subscriptionRepository;

    public UserController(
            SubscriptionPackRepository packRepository,
            UserSubscriptionRepository subscriptionRepository
    ) {
        this.packRepository = packRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    @PostMapping("/buy-pack/{packId}")
    public UserSubscription buyPack(
            @PathVariable Long packId,
            @RequestParam String userId
    ) {

        SubscriptionPack pack =
                packRepository.findById(packId)
                        .orElseThrow();

        UserSubscription subscription =
                new UserSubscription();

        subscription.setUserId(userId);

        subscription.setApiKey(
                UUID.randomUUID().toString()
        );

        subscription.setPurchaseDate(LocalDateTime.now());

        subscription.setExpiryDate(
                LocalDateTime.now()
                        .plusDays(pack.getDurationInDays())
        );

        subscription.setSubscriptionPack(pack);

        return subscriptionRepository.save(subscription);
    }
}