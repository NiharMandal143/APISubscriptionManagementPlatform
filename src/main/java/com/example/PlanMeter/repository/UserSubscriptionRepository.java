package com.example.PlanMeter.repository;
import com.example.PlanMeter.entity.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {
    Optional<UserSubscription> findByUserId(String userId);
//    Optional<UserSubscription> findByApiKey(String apiKey);
    Optional<UserSubscription> findByApiKey(String apiKey);
}