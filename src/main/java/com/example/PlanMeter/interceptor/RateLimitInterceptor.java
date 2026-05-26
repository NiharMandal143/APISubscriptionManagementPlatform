package com.example.PlanMeter.interceptor;
//
//import com.example.PlanMeter.entity.ApiUsageLog;
//import com.example.PlanMeter.repository.ApiUsageLogRepository;
//import com.example.PlanMeter.repository.UserSubscriptionRepository;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//import java.time.LocalDateTime;
//
//import com.example.PlanMeter.entity.UserSubscription;
//
//import java.util.Optional;
//
//@Component
//public class RateLimitInterceptor implements HandlerInterceptor {
//
//    private final UserSubscriptionRepository subscriptionRepository;
//    private final ApiUsageLogRepository usageLogRepository;
//
//    public RateLimitInterceptor(
//            UserSubscriptionRepository subscriptionRepository,
//            ApiUsageLogRepository usageLogRepository
//    ) {
//        this.subscriptionRepository = subscriptionRepository;
//        this.usageLogRepository = usageLogRepository;
//    }
//
//    @Override
//    public boolean preHandle(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            Object handler
//    ) throws Exception {
//
//        String requestURI = request.getRequestURI();
//
//        // Skip non-API endpoints and report endpoints
//        if (!requestURI.startsWith("/api/")
//                || requestURI.contains("/reports/")) {
//            return true;
//        }
//
//        // Read API key
//        String apiKey = request.getHeader("X-API-KEY");
//
//        // Validate API key presence
//        if (apiKey == null || apiKey.isEmpty()) {
//
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//
//            response.getWriter().write(
//                    "Missing X-API-KEY header."
//            );
//
//            return false;
//        }
//
//        // Find subscription
//        Optional<UserSubscription> subOptional =
//                subscriptionRepository.findByUserId(apiKey);
//
//        // Invalid API key
//        if (subOptional.isEmpty()) {
//
//            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//
//            response.getWriter().write(
//                    "Invalid or unregistered API Key."
//            );
//
//            return false;
//        }
//
//        UserSubscription sub = subOptional.get();
//
//        // Get max allowed calls from subscription plan
//        int maxAllowed =
//                sub.getSubscriptionPack().getMaxCalls();
//
//        // Count already used API calls from database
//        long usedCalls =
//                usageLogRepository.countByUserId(apiKey);
//
//        // BLOCK if quota exceeded
//        if (usedCalls >= maxAllowed) {
//
//            response.setStatus(429);
//
//            response.getWriter().write(
//                    "API Quota Exceeded for your subscription plan!"
//            );
//
//            return false;
//        }
//
//        // Save API usage log
//        saveUsageLog(apiKey, requestURI);
//
//        return true;
//    }
//
//    private void saveUsageLog(String apiKey, String endpoint) {
//
//        subscriptionRepository.findByUserId(apiKey)
//                .ifPresent(sub -> {
//
//                    ApiUsageLog log = new ApiUsageLog();
//
//                    log.setUserId(apiKey);
//                    log.setEndpoint(endpoint);
//                    log.setCalledAt(LocalDateTime.now());
//                    log.setSubscriptionPack(
//                            sub.getSubscriptionPack()
//                    );
//
//                    usageLogRepository.save(log);
//                });
//    }
//}



import com.example.PlanMeter.entity.ApiUsageLog;
import com.example.PlanMeter.entity.UserSubscription;
import com.example.PlanMeter.repository.ApiUsageLogRepository;
import com.example.PlanMeter.repository.UserSubscriptionRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final UserSubscriptionRepository subscriptionRepository;
    private final ApiUsageLogRepository usageLogRepository;

    public RateLimitInterceptor(
            UserSubscriptionRepository subscriptionRepository,
            ApiUsageLogRepository usageLogRepository
    ) {
        this.subscriptionRepository = subscriptionRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) throws Exception {

        String requestURI = request.getRequestURI();

        // Skip non-api endpoints and reports
        if (!requestURI.startsWith("/api/")
                || requestURI.contains("/reports/")) {
            return true;
        }

        // Read API key from header
        String apiKey = request.getHeader("X-API-KEY");

        // Missing API key
        if (apiKey == null || apiKey.isEmpty()) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            response.getWriter().write(
                    "Missing X-API-KEY header."
            );

            return false;
        }

        // Find user subscription using API key
        Optional<UserSubscription> subOptional =
                subscriptionRepository.findByApiKey(apiKey);

        // Invalid API key
        if (subOptional.isEmpty()) {

            response.setStatus(HttpServletResponse.SC_FORBIDDEN);

            response.getWriter().write(
                    "Invalid or unregistered API Key."
            );

            return false;
        }

        UserSubscription sub = subOptional.get();

        // Check subscription expiry
        if (sub.getExpiryDate() != null
                && LocalDateTime.now().isAfter(sub.getExpiryDate())) {

            response.setStatus(HttpServletResponse.SC_FORBIDDEN);

            response.getWriter().write(
                    "Subscription expired."
            );

            return false;
        }

        // Get subscription quota
        int maxAllowed =
                sub.getSubscriptionPack().getMaxCalls();

        // Count API usage from DB
        long usedCalls =
                usageLogRepository.countByUserId(
                        sub.getUserId()
                );

        // Block if limit exceeded
        if (usedCalls >= maxAllowed) {

            response.setStatus(429);

            response.getWriter().write(
                    "API Quota Exceeded for your subscription plan!"
            );

            return false;
        }

        // Save API usage log
        saveUsageLog(sub, requestURI);

        return true;
    }

    private void saveUsageLog(
            UserSubscription sub,
            String endpoint
    ) {

        ApiUsageLog log = new ApiUsageLog();

        log.setUserId(sub.getUserId());

        log.setEndpoint(endpoint);

        log.setCalledAt(LocalDateTime.now());

        log.setSubscriptionPack(
                sub.getSubscriptionPack()
        );

        usageLogRepository.save(log);
    }
}