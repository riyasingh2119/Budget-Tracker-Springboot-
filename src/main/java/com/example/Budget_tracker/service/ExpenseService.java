package com.example.Budget_tracker.service;

import com.example.Budget_tracker.dto.ExpenseSubmitRequest;
import com.example.Budget_tracker.entities.BudgetCategory;
import com.example.Budget_tracker.entities.RestaurantExpense;
import com.example.Budget_tracker.entities.User;
import com.example.Budget_tracker.repository.BudgetCategoryRepository;
import com.example.Budget_tracker.repository.RestaurantExpenseRepository;
import com.example.Budget_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExpenseService {

    private final RestaurantExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final BudgetCategoryRepository categoryRepository;

    public ExpenseService(RestaurantExpenseRepository expenseRepository, 
                          UserRepository userRepository, 
                          BudgetCategoryRepository categoryRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    // Notice we pass in the userEmail. We will grab this from their JWT token!
    public String submitExpense(ExpenseSubmitRequest request, String userEmail) {
        
        // 1. Find the logged-in user in the database
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // 2. Find the specific budget category they are billing this to
        BudgetCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found!"));

        // 3. Create the actual Expense record
        RestaurantExpense expense = new RestaurantExpense();
        expense.setAmount(request.getAmount());
        expense.setDate(request.getDate());
        expense.setDescription(request.getDescription());
        expense.setUser(user);
        expense.setBudgetCategory(category);
        // Note: The status automatically defaults to 'SUBMITTED' thanks to our Entity!

        // 4. Save it
        expenseRepository.save(expense);

        return "Expense submitted successfully!";
    }
    
 // Method to get all expenses for the dashboard
    public List<RestaurantExpense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Method for the Owner to Approve or Reject an expense
    public String approveExpense(Long expenseId, String newStatus) {
        RestaurantExpense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found!"));
        
        // Update the status (e.g., "APPROVED" or "REJECTED")
        expense.setStatus(newStatus);
        expenseRepository.save(expense);
        
        return "Expense marked as " + newStatus;
    }
}