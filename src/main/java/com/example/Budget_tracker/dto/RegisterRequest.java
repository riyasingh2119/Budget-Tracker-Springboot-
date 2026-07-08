package com.example.Budget_tracker.dto;

import com.example.Budget_tracker.entities.entities;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private entities role;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public entities getRole() {
		return role;
	}
	public void setRole(entities role) {
		this.role = role;
	}

    // Tip: Generate Getters and Setters here using your IDE
}