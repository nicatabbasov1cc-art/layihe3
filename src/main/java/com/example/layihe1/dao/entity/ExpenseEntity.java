

package com.example.layihe1.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@Entity
//@Table(name = "expenses")
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ExpenseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

   String description;
   Double amount;
   LocalDate date;

    @ManyToOne
    // @JoinColumn(name = "category_id")
    CategoryEntity category;
}

