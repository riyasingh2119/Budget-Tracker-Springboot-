package com.example.Budget_tracker.dto;

import java.time.LocalDate;

public class ExpenseSubmitRequest {
    
    private Double amount;
    private LocalDate date;
    private String description;
    private Long categoryId;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
