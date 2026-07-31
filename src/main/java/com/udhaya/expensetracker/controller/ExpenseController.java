package com.udhaya.expensetracker.controller;

import com.udhaya.expensetracker.model.Expense;
import com.udhaya.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return service.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getAllExpenses() {
        return service.getAllExpenses();
    }

    @GetMapping("/category/{category}")
    public List<Expense> getExpensesByCategory(@PathVariable String category) {
        return service.getExpensesByCategory(category);
    }

    @GetMapping("/total")
    public double getTotalExpenses() {
        return service.getTotalExpenses();
    }

    @GetMapping("/total/{category}")
    public double getTotalByCategory(@PathVariable String category) {
        return service.getTotalByCategory(category);
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        boolean deleted = service.deleteExpense(id);

        if (deleted) {
            return "Expense deleted successfully";
        } else {
            return "Expense not found";
        }
    }
}