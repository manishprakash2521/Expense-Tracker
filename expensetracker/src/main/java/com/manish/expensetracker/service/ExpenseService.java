package com.manish.expensetracker.service;

import com.manish.expensetracker.entity.Expense;
import com.manish.expensetracker.repository.ExpenseRepository;
import exception.ExpenseNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    @Autowired
    ExpenseRepository repository;

    public Expense saveExpense(Expense expense) {
        return repository.save(expense);
    }

    public List<Expense> getAllExpense() {
        return repository.findAll();
    }

    public Expense getExpenseById(Long id) {
        Optional<Expense> expense = repository.findById(id);

        if (expense.isEmpty()) {
            throw new ExpenseNotFoundException("Expense not found");
        }

        return expense.get();
    }

    public String deleteExpenseById(Long id) {
        Optional<Expense> expense = repository.findById(id);

        if (expense.isEmpty()) {
            throw new ExpenseNotFoundException("Expense not found");
        }
        repository.delete(expense.get());
        return "Deleted successfully";
    }

    public List<Expense> getExpensesByCategory(String category){

        List<Expense> expense = repository.findByCategory(category);

        if (expense.isEmpty()){
            throw new ExpenseNotFoundException("Expense not found");
        }
        return expense;

    }

    public Double getTotalExpenses(){
       List<Expense> expenses= repository.findAll();
       return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }
}
