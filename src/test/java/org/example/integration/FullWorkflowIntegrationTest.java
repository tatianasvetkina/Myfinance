package org.example.integration;

import org.example.model.User;
import org.example.service.UserService;
import org.example.service.WalletService;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class FullWorkflowIntegrationTest {

    private UserService userService;
    private User user;
    private WalletService walletService;

    @BeforeEach
    void setup() {
        userService = new UserService();
        userService.register("ivan", "123");
        user = userService.login("ivan", "123");
        walletService = new WalletService(user.getWallet());
    }

    @Test
    void fullScenario_ShouldBehaveCorrectly() {
        walletService.addIncome(2000, "Зарплата");
        walletService.setBudget("Еда", 500);
        walletService.addExpense(300, "Еда");
        walletService.addExpense(200, "Еда");
        walletService.addExpense(100, "Еда"); // превышение

        assertTrue(walletService.getWallet().getExpensesByCategory("Еда") > 500);
        assertTrue(walletService.getWallet().getBalance() < 2000);
    }

    @Test
    void multipleCategories_ShouldBeTrackedSeparately() {
        walletService.addIncome(1000, "Зарплата");
        walletService.addExpense(200, "Еда");
        walletService.addExpense(300, "Транспорт");

        assertEquals(500, walletService.getWallet().getBalance(), 0.01);
    }
}
