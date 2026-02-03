package com.example.layihe1.controller;

import com.example.layihe1.dao.entity.FinancialGoalEntity;
import com.example.layihe1.dao.repository.GoalRepository;
import com.example.layihe1.service.GoalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// @RequiredArgsConstructor
@RequestMapping("/api/v1/goals")
@RestController

public class GoalController {
    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }

    @PostMapping("/add1")
    public FinancialGoalEntity createGoal(@RequestBody FinancialGoalEntity goal) {
        return goalService.createGoal(goal);
    }
}


// docker hansidir aktiv olan?