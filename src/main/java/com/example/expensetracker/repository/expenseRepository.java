package com.example.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.expensetracker.model.Expense;

import org.springframework.stereotype.Repository;

@Repository

public interface expenseRepository extends JpaRepository<Expense, Long> {

}
