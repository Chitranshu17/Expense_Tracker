package com.example.ExpenseTracker.services.expense;


import com.example.ExpenseTracker.Entity.Expense;
import com.example.ExpenseTracker.Repository.ExpenseRepository;
import com.example.ExpenseTracker.dto.ExpenseDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImplement implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public Expense postExpense(ExpenseDTO expenseDTO){
        return saveOrUpdateExpense(new Expense(),expenseDTO);
    }

    private Expense saveOrUpdateExpense(Expense expense, ExpenseDTO expenseDTO){
            expense.setTitle(expenseDTO.getTitle()); ///copies data from the DTO object (dto) into the entity object (expense)
            expense.setDate(expenseDTO.getDate());
            expense.setCategory(expenseDTO.getCategory());
            expense.setDescription(expenseDTO.getDescription());
            expense.setAmount(expenseDTO.getAmount());

            return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Expense::getDate).reversed())
                .collect(Collectors.toList());
    }

    public Expense getExpenseById(Long id){
        Optional <Expense> optionalExpense = expenseRepository.findById(id);

        if(optionalExpense.isPresent()){
            return optionalExpense.get();
        }

        else {
            throw new EntityNotFoundException("No Expense found with this Id :- "+id);
        }
    }

    public Expense updateExpense(Long id, ExpenseDTO expenseDTO){
        Optional<Expense> optionalExpense = expenseRepository.findById(id);
        if (optionalExpense.isPresent()){
            return saveOrUpdateExpense(optionalExpense.get(),expenseDTO);
        }else {
            throw new EntityNotFoundException("No Expense found with this Id :- "+id);
        }
    }

    public void deleteExpense(Long id ){
        Optional<Expense> optionalExpense = expenseRepository.findById(id);
        if(optionalExpense.isPresent()){
            expenseRepository.deleteById(id);
        }
        else {
            throw new EntityNotFoundException("Expense not present with ID :"+id);
        }
    }

}

/// Detailed Breakdown
///
/// dto is an instance of the ExpenseDTO class (the object received from the client via the API).
///
/// dto.getTitle() calls the getter method on the DTO to retrieve the title that was sent from the client (e.g., from Postman or a frontend form).
///
/// expense is an instance of the Expense entity class (the object that will be saved to the database).
///
/// expense.setTitle(...) sets the title field of the expense entity.
///
/// 🧠 Why It’s Written This Way
///
/// You don’t want to expose your entity (Expense) directly to the client — especially in POST/PUT requests.
///
/// So you:
///
/// Accept a DTO as input in your controller.
///
/// Map the fields from the DTO to the entity.
///
/// Save the entity to the database using JPA/Hibernate.
///
/// This line is one part of that mapping process.