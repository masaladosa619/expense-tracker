package com.expense.expense_tracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.expense.expense_tracker.DAO.ExpenseDAO;
import com.expense.expense_tracker.DAO.CategoryDAO;
import com.expense.expense_tracker.model.Expense;

@SpringBootApplication
public class ExpenseTrackerApplication implements CommandLineRunner {

	@Autowired
	ExpenseDAO expensedao;

	@Autowired
	CategoryDAO categorydao;

	@Autowired
	Expense expense;

	public static void main(String[] args) {
		SpringApplication.run(ExpenseTrackerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		System.out.println("\n===== ALL EXPENSES =====");
		for (Expense e : expensedao.fetch()) {
			System.out.println(e);
		}

		System.out.println("\n===== TOTAL EXPENSE =====");
		System.out.println(expensedao.Totalexpense());

		System.out.println("\n===== CATEGORY-WISE SPENDING =====");
		System.out.println(expensedao.category_spending());

		System.out.println("\n===== HIGHEST SPENDING CATEGORY =====");
		System.out.println(expensedao.maxSpendcategory());

		System.out.println("\n===== LAST 5 TRANSACTIONS =====");
		for (Expense e : expensedao.lastFiveTransactions()) {
			System.out.println(e);
		}

		System.out.println("\n===== TOP 3 EXPENSES =====");
		for (Expense e : expensedao.topThreeExpenses()) {
			System.out.println(e);
		}

		System.out.println("\n===== MONTHLY TOTAL =====");
		System.out.println(expensedao.monthlyTotal());

		System.out.println("\n===== BUDGET CHECK =====");
		System.out.println(expensedao.checkBudget(10000));

		System.out.println("\n===== ALL CATEGORIES =====");
		System.out.println(categorydao.getAllCategories());
	}

}
