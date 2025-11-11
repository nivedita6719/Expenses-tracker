package com.expensetracker.repository;

import com.expensetracker.model.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for Expense entity.
 * Provides CRUD operations and custom query methods.
 */
@Repository
public interface ExpenseRepository extends MongoRepository<Expense, String> {

    /**
     * Find all expenses by category.
     * @param category The category to search for
     * @return List of expenses matching the category
     */
    List<Expense> findByCategory(String category);

    /**
     * Find all expenses by date.
     * @param date The date to search for
     * @return List of expenses matching the date
     */
    List<Expense> findByDate(LocalDate date);

    /**
     * Find all expenses between two dates (inclusive).
     * @param startDate Start date
     * @param endDate End date
     * @return List of expenses within the date range
     */
    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);

    /**
     * Find all expenses by category and date.
     * @param category The category to search for
     * @param date The date to search for
     * @return List of expenses matching both category and date
     */
    List<Expense> findByCategoryAndDate(String category, LocalDate date);

    /**
     * Find all expenses with amount greater than or equal to specified amount.
     * @param amount Minimum amount
     * @return List of expenses with amount >= specified amount
     */
    @Query("{ 'amount' : { $gte : ?0 } }")
    List<Expense> findByAmountGreaterThanEqual(java.math.BigDecimal amount);

    /**
     * Find all expenses ordered by date descending (latest first).
     * @return List of expenses sorted by date descending
     */
    List<Expense> findAllByOrderByDateDesc();

    /**
     * Find all expenses by category ordered by date descending.
     * @param category The category to search for
     * @return List of expenses matching category, sorted by date descending
     */
    List<Expense> findByCategoryOrderByDateDesc(String category);
}

