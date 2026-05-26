package com.example.PlanMeter.controller;


import com.example.PlanMeter.entity.SubscriptionPack;
import com.example.PlanMeter.repository.SubscriptionPackRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/packs")
public class AdminController {

    private final SubscriptionPackRepository packRepository;

    public AdminController(
            SubscriptionPackRepository packRepository
    ) {
        this.packRepository = packRepository;
    }

    @PostMapping
    public SubscriptionPack createPack(
            @RequestBody SubscriptionPack pack
    ) {
        return packRepository.save(pack);
    }

    @GetMapping
    public List<SubscriptionPack> getAllPacks() {
        return packRepository.findAll();
    }

    @PutMapping("/{id}")
    public SubscriptionPack updatePack(
            @PathVariable Long id,
            @RequestBody SubscriptionPack updatedPack
    ) {

        SubscriptionPack pack =
                packRepository.findById(id).orElseThrow();

        pack.setName(updatedPack.getName());
        pack.setPrice(updatedPack.getPrice());
        pack.setMaxCalls(updatedPack.getMaxCalls());
        pack.setPerApiRate(updatedPack.getPerApiRate());
        pack.setDurationInDays(updatedPack.getDurationInDays());
        pack.setDescription(updatedPack.getDescription());

        return packRepository.save(pack);
    }

    @DeleteMapping("/{id}")
    public void deletePack(@PathVariable Long id) {
        packRepository.deleteById(id);
    }
}