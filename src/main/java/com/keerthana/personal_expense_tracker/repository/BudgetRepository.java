package com.keerthana.personal_expense_tracker.repository;

import com.keerthana.personal_expense_tracker.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    Optional<Budget> findByBudgetMonth(LocalDate budgetMonth);
}