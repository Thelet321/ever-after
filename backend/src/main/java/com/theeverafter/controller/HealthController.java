package com.theeverafter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

// A simple check to confirm the backend is up and reachable.
@RestController
public class HealthController {

    // GET /api/health - returns a fixed "ok" status.
    @GetMapping("/api/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "ok");
        status.put("service", "ever-after-backend");
        return status;
    }
}
