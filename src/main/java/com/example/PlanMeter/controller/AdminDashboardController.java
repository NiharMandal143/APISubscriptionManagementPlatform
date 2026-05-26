package com.example.PlanMeter.controller;

import com.example.PlanMeter.repository.ApiUsageLogRepository;
import com.example.PlanMeter.repository.SubscriptionPackRepository;
import com.example.PlanMeter.repository.UserSubscriptionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    private final SubscriptionPackRepository packRepository;
    private final UserSubscriptionRepository subscriptionRepository;
    private final ApiUsageLogRepository logRepository;

    public AdminDashboardController(
            SubscriptionPackRepository packRepository,
            UserSubscriptionRepository subscriptionRepository,
            ApiUsageLogRepository logRepository
    ) {
        this.packRepository = packRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.logRepository = logRepository;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("packs",
                packRepository.findAll());

        model.addAttribute("subscriptions",
                subscriptionRepository.findAll());

        model.addAttribute("logs",
                logRepository.findAll());

        model.addAttribute("totalLogs",
                logRepository.count());

        model.addAttribute("totalUsers",
                subscriptionRepository.count());

        model.addAttribute("totalPlans",
                packRepository.count());

        return "admin-dashboard";
    }
}