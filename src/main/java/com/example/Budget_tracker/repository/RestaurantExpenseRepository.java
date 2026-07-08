package com.example.Budget_tracker.repository;

import com.example.Budget_tracker.entities.RestaurantExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantExpenseRepository extends JpaRepository<RestaurantExpense, Long> {
}