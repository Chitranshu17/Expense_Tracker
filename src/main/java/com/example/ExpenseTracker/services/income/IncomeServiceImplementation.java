package com.example.ExpenseTracker.services.income;

import com.example.ExpenseTracker.Entity.Income;
import com.example.ExpenseTracker.Repository.IncomeRepository;
import com.example.ExpenseTracker.dto.IncomeDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IncomeServiceImplementation implements IncomeService {

    private final IncomeRepository incomeRepository;

    public Income postIncome(IncomeDTO incomeDTO){
        return saveOrUpdateIncome(new Income(),incomeDTO);
    }

    private Income saveOrUpdateIncome(Income income , IncomeDTO incomeDTO){
        income.setTitle(incomeDTO.getTitle());
        income.setDate(incomeDTO.getDate());
        income.setAmount(incomeDTO.getAmount());
        income.setCategory(incomeDTO.getCategory());
        income.setDescription(incomeDTO.getDescription());

        return incomeRepository.save(income);
    }

    public List<IncomeDTO> getAllIncome(){
        return incomeRepository.findAll().stream()
                .sorted(Comparator.comparing(Income::getDate).reversed())
                .map(Income::getIncomeDTO)
                .collect(Collectors.toList());
    }

    public Income updateIncome(Long id , IncomeDTO incomeDTO){
        Optional<Income> optionalIncome = incomeRepository.findById(id);

        if(optionalIncome.isPresent()){
            return saveOrUpdateIncome(optionalIncome.get(),incomeDTO);
        }else {
            throw  new EntityNotFoundException("Income Not found with Id :-"+id);
        }
    }

    public IncomeDTO getIncomeById(Long id){
        Optional<Income> optionalIncome = incomeRepository.findById(id);

        if(optionalIncome.isPresent()){
            return optionalIncome.get().getIncomeDTO();    // .get() retrieves the value inside the Optional if it's present
        }
        else {
            throw new EntityNotFoundException("No Income found with this Id :- "+id);
        }
    }

    public void deleteIncomeById(Long id){
        Optional<Income> optionalIncome = incomeRepository.findById(id);
        if(optionalIncome.isPresent()){
            incomeRepository.deleteById(id);
        }
        else {
            throw new EntityNotFoundException("No Income found with this Id :- "+id);
        }

    }

}

/// @Query("SELECT i FROM Income i WHERE i.id = :id")
/// Income findIncomeById(@Param("id") Long id);