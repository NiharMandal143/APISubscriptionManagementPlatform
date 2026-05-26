package com.example.PlanMeter.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class DummyApiController {

    @GetMapping("/data")
    public ResponseEntity<Map<String, String>> getSecureData() {
        return ResponseEntity.ok(Map.of(
                "status", "Success",
                "message", "This is secured production data from API Pass resource engine."
        ));
    }
}
