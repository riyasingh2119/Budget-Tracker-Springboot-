package com.example.Budget_tracker.service;

import com.example.Budget_tracker.entities.DailyRevenue;
import com.example.Budget_tracker.entities.RestaurantExpense;
import com.example.Budget_tracker.repository.DailyRevenueRepository;
import com.example.Budget_tracker.repository.RestaurantExpenseRepository;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {
    private final DailyRevenueRepository revenueRepository;
    private final RestaurantExpenseRepository expenseRepository;

    public ReportService(DailyRevenueRepository revenueRepository, RestaurantExpenseRepository expenseRepository) {
        this.revenueRepository = revenueRepository;
        this.expenseRepository = expenseRepository;
    }

    public Map<String, Object> generateProfitLossReport() {
        // Calculate Total Revenue
        List<DailyRevenue> allRevenue = revenueRepository.findAll();
        double totalRevenue = allRevenue.stream().mapToDouble(DailyRevenue::getAmount).sum();

        // Calculate Total Approved Expenses
        List<RestaurantExpense> allExpenses = expenseRepository.findAll();
        double totalExpenses = allExpenses.stream()
                .filter(exp -> "APPROVED".equals(exp.getStatus()))
                .mapToDouble(RestaurantExpense::getAmount).sum();

        // Calculate Net Profit
        double netProfit = totalRevenue - totalExpenses;

        // Package it into a JSON map
        Map<String, Object> report = new HashMap<>();
        report.put("totalRevenue", totalRevenue);
        report.put("totalExpenses", totalExpenses);
        report.put("netProfit", netProfit);

        return report;
    }
}