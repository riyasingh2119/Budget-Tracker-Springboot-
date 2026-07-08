package com.example.Budget_tracker.service;
import com.example.Budget_tracker.dto.RevenueSubmitRequest;
import com.example.Budget_tracker.entities.DailyRevenue;
import com.example.Budget_tracker.repository.DailyRevenueRepository;
import org.springframework.stereotype.Service;

@Service
public class RevenueService {
    private final DailyRevenueRepository revenueRepository;

    public RevenueService(DailyRevenueRepository revenueRepository) {
        this.revenueRepository = revenueRepository;
    }

    public String recordRevenue(RevenueSubmitRequest request) {
        DailyRevenue revenue = new DailyRevenue();
        revenue.setAmount(request.getAmount());
        revenue.setDate(request.getDate());
        revenueRepository.save(revenue);
        return "Daily revenue recorded successfully!";
    }
}