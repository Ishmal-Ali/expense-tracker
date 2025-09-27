package com.example.expensetracker.controller;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.services.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class expenseController {


	 private final ExpenseService expenseService;

	    public expenseController(ExpenseService expenseService) {
	        this.expenseService = expenseService;
	    }

	    // Add Expense
	    @PostMapping
	    public Expense addExpense(@RequestBody Expense expense) {
	        return expenseService.addExpense(expense);
	    }

	    // Get All Expenses
	    @GetMapping
	    public List<Expense> getAllExpenses() {
	        return expenseService.getAllExpenses();
	    }

	    // Delete Expense by ID
	    @DeleteMapping("/{id}")
	    public String deleteExpense(@PathVariable Long id) {
	        expenseService.deleteExpense(id);
	        return "Expense deleted with id: " + id;
	    }
	}


