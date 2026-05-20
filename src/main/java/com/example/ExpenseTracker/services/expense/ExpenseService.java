package com.example.ExpenseTracker.services.expense;

import com.example.ExpenseTracker.Entity.Expense;
import com.example.ExpenseTracker.dto.ExpenseDTO;

import java.util.List;

public interface ExpenseService {

    ///  All methods in an interface are implicitly public and abstract (unless they are default or static).
    Expense postExpense(ExpenseDTO expenseDTO);

    List<Expense> getAllExpenses();

    Expense getExpenseById(Long id);

    Expense updateExpense(Long id, ExpenseDTO expenseDTO);

    void deleteExpense(Long id );
}
