package com.example.Budget_tracker.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "budget_categories")
public class BudgetCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private Double monthlyLimit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private entities allowedRole;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getMonthlyLimit() {
		return monthlyLimit;
	}

	public void setMonthlyLimit(Double monthlyLimit) {
		this.monthlyLimit = monthlyLimit;
	}

	public entities getAllowedRole() {
		return allowedRole;
	}

	public void setAllowedRole(entities allowedRole) {
		this.allowedRole = allowedRole;
	} 
    
    // Tip: Generate Getters and Setters here
}
