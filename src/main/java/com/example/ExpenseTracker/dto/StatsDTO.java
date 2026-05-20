package com.example.ExpenseTracker.dto;

import com.example.ExpenseTracker.Entity.Expense;
import com.example.ExpenseTracker.Entity.Income;
import lombok.Data;

import java.time.LocalDate;
@Data
public class StatsDTO {
   private Double income;

   private double expense;

   private Income latestIncome;

   private Expense latestExpense;

   private Double balance;

   private Double minIncome;

   private  Double maxIncome;

   private Double minExpense;

   private  Double maxExpense;



}
