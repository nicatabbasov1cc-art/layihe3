package com.example.layihe1.service;

import com.example.layihe1.dao.entity.ExpenseEntity;
import com.example.layihe1.dao.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
// @RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public ExpenseEntity addExpense(ExpenseEntity expense) {
        return expenseRepository.save(expense);
    }

    public List<ExpenseEntity> getExpensesByPeriod(LocalDate start, LocalDate end) {
        return expenseRepository.findByDateBetween(start, end);
}}
