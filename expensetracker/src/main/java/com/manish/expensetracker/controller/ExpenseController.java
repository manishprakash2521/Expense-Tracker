package com.manish.expensetracker.controller;

import com.manish.expensetracker.entity.Expense;
import com.manish.expensetracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {


    @Autowired
    ExpenseService service;

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return service.saveExpense(expense);
    }

    @GetMapping
    public List<Expense> getExpenses() {
        return service.getAllExpense();
    }


    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Long id) {
        return service.getExpenseById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteExpenseById(@PathVariable Long id) {
        return service.deleteExpenseById(id);
    }

    @GetMapping("category/{category}")
    public List<Expense> getExpensesByCategory(@PathVariable String category){
        return service.getExpensesByCategory(category);
    }

    @GetMapping("/total")
    public Double getTotalExpenses(){
        return service.getTotalExpenses();
    }


}
