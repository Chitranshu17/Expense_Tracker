package com.example.ExpenseTracker.Entity;


import com.example.ExpenseTracker.dto.IncomeDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Income {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;

    private int amount;

    private String category;

    private LocalDate date;

    private String description;

        public IncomeDTO getIncomeDTO(){
        IncomeDTO incomeDTO = new IncomeDTO();

        incomeDTO.setId(id);
        incomeDTO.setDate(date);
        incomeDTO.setAmount(amount);
        incomeDTO.setTitle(title);
        incomeDTO.setCategory(category);
        incomeDTO.setDescription(description);

        return incomeDTO;
    }

}
