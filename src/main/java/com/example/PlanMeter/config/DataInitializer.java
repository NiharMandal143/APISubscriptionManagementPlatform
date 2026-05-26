package com.example.PlanMeter.config;

import com.example.PlanMeter.entity.SubscriptionPack;
import com.example.PlanMeter.entity.UserSubscription;
import com.example.PlanMeter.repository.SubscriptionPackRepository;
import com.example.PlanMeter.repository.UserSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import com.example.PlanMeter.entity.AppUser;
import com.example.PlanMeter.entity.Role;
import com.example.PlanMeter.repository.AppUserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SubscriptionPackRepository packRepository;
    private final UserSubscriptionRepository userSubscriptionRepository;

    private final AppUserRepository appUserRepository;

    @Autowired
    public DataInitializer(SubscriptionPackRepository packRepository, UserSubscriptionRepository userSubscriptionRepository, AppUserRepository appUserRepository) {
        this.packRepository = packRepository;
        this.userSubscriptionRepository = userSubscriptionRepository;
        this.appUserRepository = appUserRepository;
    }

//    @Override
//    public void run(String... args) throws Exception {
//        // 1. Create Basic Pack ($10 for 100 calls, rate per call = $0.10)
//        SubscriptionPack basicPack = new SubscriptionPack();
//        basicPack.setName("Basic");
//        basicPack.setPrice(new BigDecimal("10.00"));
//        basicPack.setMaxCalls(100);
//        basicPack.setPerApiRate(new BigDecimal("0.1000"));
//        packRepository.save(basicPack);
//
//        // 2. Create Premium Pack ($15 for 200 calls, rate per call = $0.075)
//        SubscriptionPack premiumPack = new SubscriptionPack();
//        premiumPack.setName("Premium");
//        premiumPack.setPrice(new BigDecimal("15.00"));
//        premiumPack.setMaxCalls(200);
//        premiumPack.setPerApiRate(new BigDecimal("0.0750"));
//        packRepository.save(premiumPack);
//
//        // 3. Create a Test User on the Basic Plan
//        UserSubscription user1 = new UserSubscription();
//        user1.setUserId("user_basic_key");
//        user1.setSubscriptionPack(basicPack);
//        user1.setPurchaseDate(LocalDateTime.now());
//        userSubscriptionRepository.save(user1);
//
//        // 4. Create a Test User on the Premium Plan
//        UserSubscription user2 = new UserSubscription();
//        user2.setUserId("user_premium_key");
//        user2.setSubscriptionPack(premiumPack);
//        user2.setPurchaseDate(LocalDateTime.now());
//        userSubscriptionRepository.save(user2);
//
//        System.out.println(">> Database pre-populated with subscription tiers and sample keys!");
//    }
//
@Override
public void run(String... args) throws Exception {

    // Prevent duplicate inserts
    if(userSubscriptionRepository.count() > 0) {
        System.out.println("Sample data already exists. Skipping initialization.");
        return;
    }

    // BASIC PACK
    SubscriptionPack basicPack = new SubscriptionPack();
    basicPack.setName("Basic");
    basicPack.setPrice(new BigDecimal("10.00"));
    basicPack.setMaxCalls(100);
    basicPack.setPerApiRate(new BigDecimal("0.1000"));

    packRepository.save(basicPack);

    // PREMIUM PACK
    SubscriptionPack premiumPack = new SubscriptionPack();
    premiumPack.setName("Premium");
    premiumPack.setPrice(new BigDecimal("15.00"));
    premiumPack.setMaxCalls(200);
    premiumPack.setPerApiRate(new BigDecimal("0.0750"));

    packRepository.save(premiumPack);

    // BASIC USER
//    UserSubscription user1 = new UserSubscription();
//    user1.setUserId("user_basic_key");
//    user1.setSubscriptionPack(basicPack);
//    user1.setPurchaseDate(LocalDateTime.now());
//
//    userSubscriptionRepository.save(user1);

    UserSubscription user1 = new UserSubscription();

    user1.setUserId("basic_user");

    user1.setApiKey(
            UUID.randomUUID().toString()
    );

    user1.setSubscriptionPack(basicPack);

    user1.setPurchaseDate(LocalDateTime.now());

    user1.setExpiryDate(
            LocalDateTime.now().plusDays(30)
    );

    userSubscriptionRepository.save(user1);

    // PREMIUM USER
//    UserSubscription user2 = new UserSubscription();
//    user2.setUserId("user_premium_key");
//    user2.setSubscriptionPack(premiumPack);
//    user2.setPurchaseDate(LocalDateTime.now());
//
//    userSubscriptionRepository.save(user2);
    UserSubscription user2 = new UserSubscription();

    user2.setUserId("premium_user");

    user2.setApiKey(
            UUID.randomUUID().toString()
    );

    user2.setSubscriptionPack(premiumPack);

    user2.setPurchaseDate(LocalDateTime.now());

    user2.setExpiryDate(
            LocalDateTime.now().plusDays(30)
    );

    userSubscriptionRepository.save(user2);

    // ADMIN LOGIN USER
    AppUser admin = new AppUser();

    admin.setUsername("admin");
    admin.setPassword("admin123");
    admin.setRole(Role.ADMIN);

    appUserRepository.save(admin);

// NORMAL USER LOGIN
    AppUser user = new AppUser();

    user.setUsername("nihar");
    user.setPassword("user123");
    user.setRole(Role.USER);

    appUserRepository.save(user);
    System.out.println("Sample data inserted successfully.");
}

}