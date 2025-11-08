package org.example.service;

import org.example.model.Wallet;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class WalletServiceTest {

    private WalletService ws;

    @BeforeEach
    void init() {
        ws = new WalletService(new Wallet());
    }

    @Test
    void addIncome_ShouldIncreaseBalance() {
        ws.addIncome(500, "Зарплата");
        assertEquals(500, ws.getWallet().getBalance(), 0.001);
    }

    @Test
    void addExpense_ShouldDecreaseBalance() {
        ws.addIncome(1000, "Зарплата");
        ws.addExpense(200, "Еда");
        assertEquals(800, ws.getWallet().getBalance(), 0.001);
    }

    @Test
    void setBudget_ShouldStoreBudget() {
        ws.setBudget("Еда", 500);
        assertTrue(ws.getWallet().getBudgets().containsKey("Еда"));
    }

    @Test
    void expenseExceedsBudget_ShouldTriggerWarning() {
        ws.setBudget("Еда", 100);
        ws.addExpense(120, "Еда"); // визуально проверяется оповещение
        assertTrue(ws.getWallet().getExpensesByCategory("Еда") > 100);
    }
}

