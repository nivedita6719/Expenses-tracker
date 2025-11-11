package com.expensetracker.service;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Expense operations.
 * Contains business logic for managing expenses.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    /**
     * Add a new expense.
     * @param expense The expense to add
     * @return The saved expense with generated ID
     */
    public Expense addExpense(Expense expense) {
        log.info("Adding new expense: {}", expense.getTitle());
        Expense savedExpense = expenseRepository.save(expense);
        log.info("Expense added successfully with ID: {}", savedExpense.getId());
        return savedExpense;
    }

    /**
     * Get all expenses.
     * @return List of all expenses
     */
    public List<Expense> getAllExpenses() {
        log.info("Fetching all expenses");
        return expenseRepository.findAll();
    }

    /**
     * Get all expenses ordered by date (latest first).
     * @return List of expenses sorted by date descending
     */
    public List<Expense> getAllExpensesOrderedByDate() {
        log.info("Fetching all expenses ordered by date");
        return expenseRepository.findAllByOrderByDateDesc();
    }

    /**
     * Get expense by ID.
     * @param id The expense ID
     * @return Optional containing the expense if found
     */
    public Optional<Expense> getExpenseById(String id) {
        log.info("Fetching expense with ID: {}", id);
        return expenseRepository.findById(id);
    }

    /**
     * Get expenses by category.
     * @param category The category to filter by
     * @return List of expenses in the specified category
     */
    public List<Expense> getExpensesByCategory(String category) {
        log.info("Fetching expenses for category: {}", category);
        return expenseRepository.findByCategory(category);
    }

    /**
     * Get expenses by date.
     * @param date The date to filter by
     * @return List of expenses on the specified date
     */
    public List<Expense> getExpensesByDate(LocalDate date) {
        log.info("Fetching expenses for date: {}", date);
        return expenseRepository.findByDate(date);
    }

    /**
     * Get expenses between two dates.
     * @param startDate Start date (inclusive)
     * @param endDate End date (inclusive)
     * @return List of expenses within the date range
     */
    public List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        log.info("Fetching expenses between {} and {}", startDate, endDate);
        return expenseRepository.findByDateBetween(startDate, endDate);
    }

    /**
     * Get expenses by category and date.
     * @param category The category to filter by
     * @param date The date to filter by
     * @return List of expenses matching both criteria
     */
    public List<Expense> getExpensesByCategoryAndDate(String category, LocalDate date) {
        log.info("Fetching expenses for category: {} and date: {}", category, date);
        return expenseRepository.findByCategoryAndDate(category, date);
    }

    /**
     * Delete expense by ID.
     * @param id The expense ID to delete
     * @return true if expense was deleted, false if not found
     */
    public boolean deleteExpense(String id) {
        log.info("Deleting expense with ID: {}", id);
        if (expenseRepository.existsById(id)) {
            expenseRepository.deleteById(id);
            log.info("Expense deleted successfully");
            return true;
        } else {
            log.warn("Expense with ID {} not found", id);
            return false;
        }
    }

    /**
     * Check if expense exists by ID.
     * @param id The expense ID
     * @return true if expense exists, false otherwise
     */
    public boolean expenseExists(String id) {
        return expenseRepository.existsById(id);
    }
}

