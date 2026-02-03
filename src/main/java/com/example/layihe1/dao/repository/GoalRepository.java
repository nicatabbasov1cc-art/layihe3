package com.example.layihe1.dao.repository;

import com.example.layihe1.dao.entity.ExpenseEntity;
import com.example.layihe1.dao.entity.FinancialGoalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface GoalRepository extends JpaRepository<FinancialGoalEntity,Long> {

}

