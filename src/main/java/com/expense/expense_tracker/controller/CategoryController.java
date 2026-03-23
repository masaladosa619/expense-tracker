package com.expense.expense_tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.expense.expense_tracker.DAO.CategoryDAO;
import com.expense.expense_tracker.model.Category;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {

    @Autowired
    CategoryDAO categorydao;

    @GetMapping("/categories")
    public List<Category> getAllCategories() {
        return categorydao.getAllCategories();
    }

    @PostMapping("/categories/add")
    public String addCategory(@RequestBody Category category) {
        categorydao.addCategory(category.getName());
        return "Category added!";
    }
}
