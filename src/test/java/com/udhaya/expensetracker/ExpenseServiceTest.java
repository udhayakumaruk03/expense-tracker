package com.udhaya.expensetracker;

import com.udhaya.expensetracker.model.Expense;
import com.udhaya.expensetracker.repository.ExpenseRepository;
import com.udhaya.expensetracker.service.ExpenseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExpenseServiceTest {

    private ExpenseService service;

    @BeforeEach
    void setUp() {
        ExpenseRepository repository = new ExpenseRepository();
        service = new ExpenseService(repository);
    }

    @Test
    void testAddExpense() {
        Expense expense = new Expense(1L, "Groceries", 2500.0, "Food", LocalDate.now());

        Expense saved = service.addExpense(expense);

        assertNotNull(saved);
        assertEquals("Groceries", saved.getTitle());
        assertEquals(2500.0, saved.getAmount());
    }

    @Test
    void testGetAllExpenses() {
        service.addExpense(new Expense(1L, "Fuel", 1000.0, "Travel", LocalDate.now()));

        List<Expense> expenses = service.getAllExpenses();

        assertEquals(1, expenses.size());
    }

    @Test
    void testGetExpensesByCategory() {
        service.addExpense(new Expense(1L, "Lunch", 300.0, "Food", LocalDate.now()));
        service.addExpense(new Expense(2L, "Petrol", 800.0, "Travel", LocalDate.now()));

        List<Expense> foodExpenses = service.getExpensesByCategory("Food");

        assertEquals(1, foodExpenses.size());
        assertEquals("Food", foodExpenses.get(0).getCategory());
    }

    @Test
    void testGetTotalExpenses() {
        service.addExpense(new Expense(1L, "Groceries", 1000.0, "Food", LocalDate.now()));
        service.addExpense(new Expense(2L, "Fuel", 500.0, "Travel", LocalDate.now()));

        assertEquals(1500.0, service.getTotalExpenses());
    }

    @Test
    void testGetTotalByCategory() {
        service.addExpense(new Expense(1L, "Lunch", 300.0, "Food", LocalDate.now()));
        service.addExpense(new Expense(2L, "Dinner", 700.0, "Food", LocalDate.now()));
        service.addExpense(new Expense(3L, "Fuel", 500.0, "Travel", LocalDate.now()));

        assertEquals(1000.0, service.getTotalByCategory("Food"));
    }

    @Test
    void testDeleteExpense() {
        service.addExpense(new Expense(1L, "Book", 500.0, "Education", LocalDate.now()));

        assertTrue(service.deleteExpense(1L));
        assertEquals(0, service.getAllExpenses().size());
    }
}