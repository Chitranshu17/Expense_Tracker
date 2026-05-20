package com.example.ExpenseTracker.services.Stats;

import com.example.ExpenseTracker.dto.GraphDTO;
import com.example.ExpenseTracker.dto.StatsDTO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatsService {

    GraphDTO getChartData();

    StatsDTO getStats();
}
