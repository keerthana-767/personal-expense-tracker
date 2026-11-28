package com.keerthana.personal_expense_tracker.controller;

import com.keerthana.personal_expense_tracker.service.ExpenseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/budget")
public class BudgetController {

    private final ExpenseService expenseService;

    public BudgetController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/new")
    public String showBudgetForm() {
        return "budget-form";
    }

    @PostMapping("/save")
    public String saveBudget(@RequestParam BigDecimal amount) {

        expenseService.saveBudget(amount);

        return "redirect:/expenses";
    }
}