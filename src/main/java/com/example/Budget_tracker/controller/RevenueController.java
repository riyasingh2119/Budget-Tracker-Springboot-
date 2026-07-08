package com.example.Budget_tracker.controller;

import com.example.Budget_tracker.dto.RevenueSubmitRequest;
import com.example.Budget_tracker.service.RevenueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/revenue")
public class RevenueController {
    private final RevenueService revenueService;

    public RevenueController(RevenueService revenueService) {
        this.revenueService = revenueService;
    }

    @PostMapping
    public ResponseEntity<?> recordRevenue(@RequestBody RevenueSubmitRequest request) {
        return ResponseEntity.ok(revenueService.recordRevenue(request));
    }
}