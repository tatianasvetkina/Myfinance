package org.example.model;

import java.util.*;

public class Wallet {

    private List<Transaction> transactions = new ArrayList<>();
    private Map<String, Budget> budgets = new HashMap<>();
    private double balance = 0.0;

    public void addTransaction(Transaction t) {
        transactions.add(t);
        updateBalance(t);
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setBudget(String category, double limit) {
        budgets.put(category, new Budget(category, limit));
    }

    public Map<String, Budget> getBudgets() {
        return budgets;
    }

    public double getSpentForCategory(String category) {
        return transactions.stream()
                .filter(t -> !t.isIncome() && t.getCategory().equalsIgnoreCase(category))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public double getExpensesByCategory(String category) {
        return getSpentForCategory(category);
    }

    private void updateBalance(Transaction t) {
        if (t.isIncome()) {
            balance += t.getAmount();
        } else {
            balance -= t.getAmount();
        }
    }
}
