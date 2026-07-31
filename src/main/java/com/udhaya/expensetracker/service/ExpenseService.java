package com.udhaya.expensetracker.service;

import com.udhaya.expensetracker.model.Expense;
import com.udhaya.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Add Expense
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Get Expenses By Category
    public List<Expense> getExpensesByCategory(String category) {
        return repository.findAll()
                .stream()
                .filter(expense -> category != null
                        && expense.getCategory() != null
                        && expense.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Get Total Expense
    public double getTotalExpenses() {
        return repository.findAll()
                .stream()
                .mapToDouble(expense -> expense.getAmount() != null ? expense.getAmount() : 0.0)
                .sum();
    }

    // Get Total Expense By Category
    public double getTotalByCategory(String category) {
    return repository.findAll()
            .stream()
            .filter(expense -> category != null
                    && expense.getCategory() != null
                    && expense.getCategory().equalsIgnoreCase(category))
            .mapToDouble(expense -> expense.getAmount() != null ? expense.getAmount() : 0.0)
            .sum();
}

    // Delete Expense
    public boolean deleteExpense(Long id) {
        return repository.deleteById(id);
    }
}