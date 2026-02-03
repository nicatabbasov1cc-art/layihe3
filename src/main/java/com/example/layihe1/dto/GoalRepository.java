package com.example.layihe1.dto;

import com.example.layihe1.enums.PeriodType;
import lombok.Data;

@Data
public class GoalRepository {
    private String title;
    private double targetAmount;
    private PeriodType period;
}
