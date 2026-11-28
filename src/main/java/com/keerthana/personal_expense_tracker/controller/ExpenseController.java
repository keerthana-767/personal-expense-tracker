package com.keerthana.personal_expense_tracker.controller;

import com.keerthana.personal_expense_tracker.entity.Expense;
import com.keerthana.personal_expense_tracker.service.ExpenseService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

import com.keerthana.personal_expense_tracker.entity.Budget;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Controller
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Display all expenses
   @GetMapping
public String listExpenses(Model model) {

    model.addAttribute("expenses", expenseService.getAllExpenses());

    model.addAttribute("totalExpenses",
            expenseService.getTotalExpenses());

    model.addAttribute("todayExpenses",
            expenseService.getTodayExpenses());

    model.addAttribute("totalTransactions",
            expenseService.getAllExpenses().size());

    // Monthly budget details
    Budget currentBudget = expenseService.getCurrentBudget().orElse(null);

    BigDecimal budgetAmount = currentBudget == null
            ? BigDecimal.ZERO
            : currentBudget.getAmount();

    BigDecimal monthlySpent = expenseService.getCurrentMonthExpenses();

    BigDecimal remainingBalance = budgetAmount.subtract(monthlySpent);

    BigDecimal budgetUsage = budgetAmount.compareTo(BigDecimal.ZERO) > 0
            ? monthlySpent.multiply(BigDecimal.valueOf(100))
                .divide(budgetAmount, 2, RoundingMode.HALF_UP)
            : BigDecimal.ZERO;

    model.addAttribute("budgetAmount", budgetAmount);
    model.addAttribute("monthlySpent", monthlySpent);
    model.addAttribute("remainingBalance", remainingBalance);
    model.addAttribute("budgetUsage", budgetUsage);

    return "expenses";
}

    // Show new expense form
    @GetMapping("/new")
    public String showForm(Model model) {
        Expense expense = new Expense();
        expense.setExpenseDate(LocalDate.now());

        model.addAttribute("expense", expense);
        return "expense-form";
    }

    // Save expense
    @PostMapping("/save")
    public String saveExpense(
            @Valid @ModelAttribute("expense") Expense expense,
            BindingResult result) {

        if (result.hasErrors()) {
            return "expense-form";
        }

        expenseService.saveExpense(expense);
        return "redirect:/expenses";
    }

    // Edit expense
    @GetMapping("/edit/{id}")
    public String editExpense(@PathVariable Long id, Model model) {

        Expense expense = expenseService.getExpenseById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid expense ID"));

        model.addAttribute("expense", expense);
        return "expense-form";
    }

    // Delete expense
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return "redirect:/expenses";
    }
}