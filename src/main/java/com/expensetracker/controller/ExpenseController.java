package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Expense operations.
 * Provides endpoints for managing expenses.
 */
@Slf4j
@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    /**
     * POST /api/expenses
     * Add a new expense.
     * 
     * @param expense The expense to add (JSON body)
     * @return Created expense with generated ID
     */
    @PostMapping
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {
        log.info("POST /api/expenses - Adding new expense: {}", expense.getTitle());
        Expense savedExpense = expenseService.addExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedExpense);
    }

    /**
     * GET /api/expenses
     * Get all expenses. Supports optional filtering by category and date.
     * 
     * Query parameters:
     * - category: Filter by category (optional)
     * - date: Filter by date in format YYYY-MM-DD (optional)
     * - startDate: Start date for range filter (optional, requires endDate)
     * - endDate: End date for range filter (optional, requires startDate)
     * 
     * @param category Optional category filter
     * @param date Optional date filter
     * @param startDate Optional start date for range filter
     * @param endDate Optional end date for range filter
     * @return List of expenses
     */
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        
        log.info("GET /api/expenses - category: {}, date: {}, startDate: {}, endDate: {}", 
                category, date, startDate, endDate);
        
        List<Expense> expenses;
        
        // Filter by category and date
        if (category != null && date != null) {
            LocalDate parsedDate = LocalDate.parse(date);
            expenses = expenseService.getExpensesByCategoryAndDate(category, parsedDate);
        }
        // Filter by date range
        else if (startDate != null && endDate != null) {
            LocalDate parsedStartDate = LocalDate.parse(startDate);
            LocalDate parsedEndDate = LocalDate.parse(endDate);
            expenses = expenseService.getExpensesByDateRange(parsedStartDate, parsedEndDate);
        }
        // Filter by category only
        else if (category != null) {
            expenses = expenseService.getExpensesByCategory(category);
        }
        // Filter by date only
        else if (date != null) {
            LocalDate parsedDate = LocalDate.parse(date);
            expenses = expenseService.getExpensesByDate(parsedDate);
        }
        // No filters - get all expenses ordered by date
        else {
            expenses = expenseService.getAllExpensesOrderedByDate();
        }
        
        return ResponseEntity.ok(expenses);
    }

    /**
     * GET /api/expenses/{id}
     * Get expense by ID.
     * 
     * @param id The expense ID
     * @return Expense if found, 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable String id) {
        log.info("GET /api/expenses/{}", id);
        Optional<Expense> expense = expenseService.getExpenseById(id);
        
        return expense.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/expenses/{id}
     * Delete expense by ID.
     * 
     * @param id The expense ID to delete
     * @return 200 if deleted, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable String id) {
        log.info("DELETE /api/expenses/{}", id);
        boolean deleted = expenseService.deleteExpense(id);
        
        if (deleted) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

