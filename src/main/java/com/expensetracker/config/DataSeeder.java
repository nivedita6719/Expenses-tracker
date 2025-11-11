package com.expensetracker.config;

import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data seeder to populate database with sample expenses for testing.
 * Only runs in development profile.
 */
@Slf4j
@Component
@Profile("!prod")
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ExpenseRepository expenseRepository;

    @Override
    public void run(String... args) {
        // Only seed if database is empty
        if (expenseRepository.count() == 0) {
            log.info("Seeding database with sample expenses...");
            
            expenseRepository.save(new Expense(
                    "Grocery Shopping",
                    new BigDecimal("125.50"),
                    "Food",
                    LocalDate.now().minusDays(2)
            ));
            
            expenseRepository.save(new Expense(
                    "Uber Ride",
                    new BigDecimal("25.00"),
                    "Transportation",
                    LocalDate.now().minusDays(1)
            ));
            
            expenseRepository.save(new Expense(
                    "Netflix Subscription",
                    new BigDecimal("15.99"),
                    "Entertainment",
                    LocalDate.now()
            ));
            
            expenseRepository.save(new Expense(
                    "Coffee Shop",
                    new BigDecimal("8.50"),
                    "Food",
                    LocalDate.now()
            ));
            
            expenseRepository.save(new Expense(
                    "Gym Membership",
                    new BigDecimal("50.00"),
                    "Health",
                    LocalDate.now().minusDays(5)
            ));
            
            expenseRepository.save(new Expense(
                    "Restaurant Dinner",
                    new BigDecimal("75.00"),
                    "Food",
                    LocalDate.now().minusDays(3)
            ));
            
            expenseRepository.save(new Expense(
                    "Gas Station",
                    new BigDecimal("45.00"),
                    "Transportation",
                    LocalDate.now().minusDays(4)
            ));
            
            expenseRepository.save(new Expense(
                    "Movie Tickets",
                    new BigDecimal("24.00"),
                    "Entertainment",
                    LocalDate.now().minusDays(6)
            ));
            
            log.info("✓ Seeded {} sample expenses", expenseRepository.count());
        } else {
            log.info("Database already contains expenses. Skipping seed.");
        }
    }
}

