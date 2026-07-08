package com.example.Budget_tracker.controller;

import com.example.Budget_tracker.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/profit-loss")
    public ResponseEntity<?> getProfitLossReport() {
        return ResponseEntity.ok(reportService.generateProfitLossReport());
    }
}