package com.example.Budget_tracker.dto;

import java.time.LocalDate;

public class RevenueSubmitRequest {
    private Double amount;
    private LocalDate date;

    // --- GETTERS AND SETTERS ---
    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}