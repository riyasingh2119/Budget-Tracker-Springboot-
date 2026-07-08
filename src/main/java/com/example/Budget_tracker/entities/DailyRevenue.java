package com.example.Budget_tracker.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "daily_revenue")
public class DailyRevenue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private LocalDate date;

    // --- GETTERS AND SETTERS ---

    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }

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