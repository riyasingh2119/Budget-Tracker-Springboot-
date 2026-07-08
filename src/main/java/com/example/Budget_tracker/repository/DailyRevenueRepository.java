package com.example.Budget_tracker.repository;

import com.example.Budget_tracker.entities.DailyRevenue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DailyRevenueRepository extends JpaRepository<DailyRevenue, Long> {
}