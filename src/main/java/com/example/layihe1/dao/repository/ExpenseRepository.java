package com.example.layihe1.dao.repository;

import com.example.layihe1.dao.entity.ExpenseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<ExpenseEntity, Long> {
    List<ExpenseEntity> findByDateBetween(LocalDate start, LocalDate end);
}
