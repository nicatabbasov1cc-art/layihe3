package com.example.layihe1.dto;

import com.example.layihe1.enums.PeriodType;
import jdk.jfr.Category;
import lombok.Data;

import java.time.LocalDate;
@Data
public class ExpenseRequest {
    private String description;
    private double amount;
    private LocalDate date;
    private Category category;
    private PeriodType period;
}

