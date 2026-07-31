package com.udhaya.expensetracker.repository;

import com.udhaya.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();

    public Expense save(Expense expense) {
        expenses.add(expense);
        return expense;
    }

    public List<Expense> findAll() {
        return expenses;
    }

    public boolean deleteById(Long id) {
        return expenses.removeIf(expense -> expense.getId().equals(id));
    }
}