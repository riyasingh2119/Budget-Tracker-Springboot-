package com.example.Budget_tracker.controller;

import com.example.Budget_tracker.dto.ExpenseSubmitRequest;
import com.example.Budget_tracker.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<?> submitExpense(@RequestBody ExpenseSubmitRequest request, Authentication authentication) {
        try {
            // Spring Security automatically extracts the email from the JWT token and puts it here!
            String userEmail = authentication.getName(); 
            
            String response = expenseService.submitExpense(request, userEmail);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
 // Endpoint to view all expenses
    @GetMapping
    public ResponseEntity<?> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    // Endpoint to approve/reject
    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveExpense(@PathVariable Long id, @RequestParam String status) {
        try {
            String response = expenseService.approveExpense(id, status);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}