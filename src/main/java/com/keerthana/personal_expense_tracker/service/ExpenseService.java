package com.keerthana.personal_expense_tracker.service;

import com.keerthana.personal_expense_tracker.entity.Expense;
import com.keerthana.personal_expense_tracker.repository.ExpenseRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.keerthana.personal_expense_tracker.entity.Budget;
import com.keerthana.personal_expense_tracker.repository.BudgetRepository;
import java.time.YearMonth;


@Service
public class ExpenseService {

    public BigDecimal getCurrentMonthExpenses() {

    YearMonth currentMonth = YearMonth.now();

    return expenseRepository.getMonthlyExpenses(
            currentMonth.atDay(1),
            currentMonth.plusMonths(1).atDay(1).minusDays(1)
    );
}

    private final BudgetRepository budgetRepository;

    public void saveBudget(BigDecimal amount) {
    LocalDate month = YearMonth.now().atDay(1);

    Budget budget = budgetRepository.findByBudgetMonth(month)
            .orElse(new Budget());

    budget.setAmount(amount);
    budget.setBudgetMonth(month);

    budgetRepository.save(budget);
}

public Optional<Budget> getCurrentBudget() {
    LocalDate month = YearMonth.now().atDay(1);
    return budgetRepository.findByBudgetMonth(month);
}

    private final ExpenseRepository expenseRepository;
    public BigDecimal getTotalExpenses() {
    return expenseRepository.getTotalExpenses();
}

public BigDecimal getTodayExpenses() {
    return expenseRepository.getTodayExpenses(LocalDate.now());
}

    public ExpenseService(ExpenseRepository expenseRepository,
                      BudgetRepository budgetRepository) {
    this.expenseRepository = expenseRepository;
    this.budgetRepository = budgetRepository;
}

    // Add or update expense
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // View all expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Find expense by ID
    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    // Delete expense
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
}