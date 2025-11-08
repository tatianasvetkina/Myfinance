package org.example.service;

import org.example.model.Transaction;
import org.example.model.Wallet;

import java.time.LocalDate;

public class WalletService {
    private Wallet wallet;

    public WalletService(Wallet wallet) {
        this.wallet = wallet;
    }

    public void addIncome(double amount, String category) {
        wallet.addTransaction(new Transaction(category, amount, true, LocalDate.now()));
    }

    public void addExpense(double amount, String category) {
        wallet.addTransaction(new Transaction(category, amount, false, LocalDate.now()));

        double spent = wallet.getExpensesByCategory(category);
        var budget = wallet.getBudgets().get(category);

        if (budget != null) {
            double limit = budget.getLimit();
            double percent = (spent / limit) * 100;
            if (percent >= 100) {
                System.out.println("Превышен лимит бюджета категории \"" + category + "\"!");
            } else if (percent >= 80) {
                System.out.println("Потрачено более 80% бюджета категории \"" + category + "\"!");
            }
        }

        if (wallet.getBalance() < 0) {
            System.out.println("Внимание! Ваш общий баланс стал отрицательным!");
        }
    }

    public void setBudget(String category, double limit) {
        wallet.setBudget(category, limit);
    }

    public void printSummary() {
        System.out.println("\nФинансовый отчёт");
        System.out.println("Общий баланс: " + wallet.getBalance());
        wallet.getBudgets().forEach((cat, bud) -> {
            double spent = wallet.getExpensesByCategory(cat);
            double remain = bud.getLimit() - spent;
            System.out.println("- " + cat + ": потрачено " + spent + " из " + bud.getLimit() + " (остаток: " + remain + ")");
        });
    }

    public Wallet getWallet() { return wallet; }
}

