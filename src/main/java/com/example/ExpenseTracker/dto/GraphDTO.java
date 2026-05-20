package com.example.ExpenseTracker.dto;


import com.example.ExpenseTracker.Entity.Expense;
import com.example.ExpenseTracker.Entity.Income;
import lombok.Data;

import java.util.List;

@Data
public class GraphDTO {

    private List<Income> incomeList;

    private List<Expense> expenseList;

}
