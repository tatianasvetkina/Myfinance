package org.example.model;

import java.time.LocalDate;

public class Transaction {
    private String category;
    private double amount;
    private boolean income;
    private LocalDate date;

    public Transaction(String category, double amount, boolean income, LocalDate date) {
        this.category = category;
        this.amount = amount;
        this.income = income;
        this.date = date;
    }

    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public boolean isIncome() { return income; }
    public LocalDate getDate() { return date; }
}
