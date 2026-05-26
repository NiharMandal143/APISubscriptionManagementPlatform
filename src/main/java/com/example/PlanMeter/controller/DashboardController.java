package com.example.PlanMeter.controller;

import com.example.PlanMeter.repository.ApiUsageLogRepository;
import com.example.PlanMeter.repository.SubscriptionPackRepository;
import com.example.PlanMeter.repository.UserSubscriptionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final SubscriptionPackRepository packRepository;
    private final UserSubscriptionRepository subscriptionRepository;
    private final ApiUsageLogRepository usageLogRepository;

    public DashboardController(SubscriptionPackRepository packRepository,
                               UserSubscriptionRepository subscriptionRepository,
                               ApiUsageLogRepository usageLogRepository) {
        this.packRepository = packRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @GetMapping("/dashboard")
    public String viewDashboard(Model model) {
        // Pass data arrays down to our HTML view layer
        model.addAttribute("packs", packRepository.findAll());
        model.addAttribute("subscriptions", subscriptionRepository.findAll());
        model.addAttribute("logs", usageLogRepository.findAll());
        return "dashboard"; // Maps to resources/templates/dashboard.html
    }
}