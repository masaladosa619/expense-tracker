package com.expense.expense_tracker.model;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class Expense {
    private int id;
    private double amount;
    private String description;
    LocalDate date;
    private int categoryId;
    

    @Override
    public String toString() {
        return "Expense [id=" + id + ", amount=" + amount + ", description=" + description + ", date=" + date
                + ", categoryId=" + categoryId + "]";
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public int getCategoryId() {
        return categoryId;
    }
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
