package com.expense.expense_tracker.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.expense.expense_tracker.DAO.ExpenseDAO;
import com.expense.expense_tracker.model.Expense;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ExpenseController {

    @Autowired
    ExpenseDAO expensedao;

    @GetMapping("/expenses")
    public List<Expense> getAllExpenses() {
        return expensedao.fetch();
    }

    @PostMapping("/expenses/add")
    public String addExpense(@RequestBody Expense expense) {
        expensedao.save(expense);
        return "Expense added!";
    }

    @PutMapping("/expenses/update")
    public String updateExpense(@RequestBody Expense expense) {
        expensedao.updateExpense(expense);
        return "Expense updated!";
    }

    @DeleteMapping("/expenses/delete/{id}")
    public String deleteExpense(@PathVariable int id) {
        expensedao.deleteExpense(id);
        return "Expense deleted!";
    }

    @GetMapping("/expenses/total")
    public double getTotalExpense() {
        return expensedao.Totalexpense();
    }

    @GetMapping("/expenses/category-spending")
    public Map<Integer, Double> getCategorySpending() {
        return expensedao.category_spending();
    }

    @GetMapping("/expenses/max-category")
    public Map<Integer, Double> getMaxCategory() {
        return expensedao.maxSpendcategory();
    }

    @GetMapping("/expenses/last-five")
    public List<Expense> getLastFive() {
        return expensedao.lastFiveTransactions();
    }

    @GetMapping("/expenses/top-three")
    public List<Expense> getTopThree() {
        return expensedao.topThreeExpenses();
    }

    @GetMapping("/expenses/monthly")
    public Map<Integer, Double> getMonthlyTotal() {
        return expensedao.monthlyTotal();
    }

    @GetMapping("/expenses/budget")
    public String checkBudget() {
        double budget = 10000;
        return expensedao.checkBudget(budget);
    }
}
