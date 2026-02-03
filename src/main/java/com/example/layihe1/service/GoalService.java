package com.example.layihe1.service;

import com.example.layihe1.dao.entity.FinancialGoalEntity;
import com.example.layihe1.dao.repository.GoalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
// @RequiredArgsConstructor
public class GoalService {


    private final GoalRepository goalRepository;

    public GoalService(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public FinancialGoalEntity createGoal(FinancialGoalEntity goal) {
        return goalRepository.save(goal);
    }
}
