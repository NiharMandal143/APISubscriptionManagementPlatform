package com.example.PlanMeter.controller;

import com.example.PlanMeter.entity.UserSubscription;
import com.example.PlanMeter.repository.ApiUsageLogRepository;
import com.example.PlanMeter.repository.UserSubscriptionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserDashboardController {

    private final UserSubscriptionRepository subscriptionRepository;
    private final ApiUsageLogRepository logRepository;

    public UserDashboardController(
            UserSubscriptionRepository subscriptionRepository,
            ApiUsageLogRepository logRepository
    ) {
        this.subscriptionRepository = subscriptionRepository;
        this.logRepository = logRepository;
    }

    @GetMapping("/user/dashboard")
    public String dashboard(
            @RequestParam String userId,
            Model model
    ) {

        UserSubscription sub = subscriptionRepository
                .findByUserId(userId)
                .orElseThrow();

        long used = logRepository.countByUserId(userId);

        int max = sub.getSubscriptionPack().getMaxCalls();

        long remaining = max - used;

        model.addAttribute("subscription", sub);
        model.addAttribute("used", used);
        model.addAttribute("remaining", remaining);
        model.addAttribute("max", max);

        return "user-dashboard";
    }
}