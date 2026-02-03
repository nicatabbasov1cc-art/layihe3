package com.example.layihe1.controller;

import com.example.layihe1.dao.entity.ExpenseEntity;
import com.example.layihe1.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

// @RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/add")
    public ExpenseEntity addExpense(@RequestBody ExpenseEntity expense) {
        return expenseService.addExpense(expense);
    }

    @GetMapping("/monthly")
    public List<ExpenseEntity> getMonthlyExpenses() {
        LocalDate now = LocalDate.now();
        return expenseService.getExpensesByPeriod(
                now.withDayOfMonth(1),
                now.withDayOfMonth(now.lengthOfMonth())
        );
    }
}

