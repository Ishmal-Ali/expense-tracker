package com.example.expensetracker.services;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.expenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
	

	 private final expenseRepository expenseRepository;

	    public ExpenseService(expenseRepository expenseRepository) {
	        this.expenseRepository = expenseRepository;
	    }

	    public Expense addExpense(Expense expense) {
	        return expenseRepository.save(expense);
	    }

	    public List<Expense> getAllExpenses() {
	        return expenseRepository.findAll();
	    }

	    public void deleteExpense(Long id) {
	        expenseRepository.deleteById(id);
	    }
	}

