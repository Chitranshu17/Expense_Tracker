package com.example.ExpenseTracker.services.income;

import com.example.ExpenseTracker.Entity.Income;
import com.example.ExpenseTracker.dto.IncomeDTO;

import java.util.List;

public interface IncomeService {

    Income postIncome(IncomeDTO incomeDTO);

    List<IncomeDTO> getAllIncome();

    Income updateIncome(Long id , IncomeDTO incomeDTO);

    IncomeDTO getIncomeById(Long id);

    void deleteIncomeById(Long id);

}
