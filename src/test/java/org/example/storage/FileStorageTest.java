package org.example.storage;

import org.example.model.Transaction;
import org.example.model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileStorageTest {

    private User user;
    private File tempFile;

    @BeforeEach
    public void setUp() throws Exception {
        user = new User("testuser", "password123");
        user.getWallet().addTransaction(new Transaction("Food", 100, false, LocalDate.now()));
        user.getWallet().setBudget("Food", 500);
        tempFile = File.createTempFile("wallet_test", ".csv");
        tempFile.deleteOnExit();
    }

    @AfterEach
    public void tearDown() {
        if (tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    public void testSaveAndLoadWallet() {
        System.out.println("Баланс перед сохранением: " + user.getWallet().getBalance());
        FileStorage.saveWallet(user);
        User loadedUser = new User("testuser", "password123");
        FileStorage.loadWallet(loadedUser);
        System.out.println("Баланс после загрузки: " + loadedUser.getWallet().getBalance());
        assertEquals(user.getWallet().getBalance(), loadedUser.getWallet().getBalance(), 0.001);
        assertTrue(loadedUser.getWallet().getBudgets().containsKey("Food"));
        assertEquals(user.getWallet().getTransactions().size(),
                loadedUser.getWallet().getTransactions().size());
    }


    @Test
    public void testExportAndImportReport() {
        FileStorage.exportReport(user, tempFile.getAbsolutePath());

        User importedUser = new User("testuser2", "password456");
        FileStorage.importReport(importedUser, tempFile.getAbsolutePath());

        assertEquals(user.getWallet().getBudgets().get("Food").getLimit(),
                importedUser.getWallet().getBudgets().get("Food").getLimit(),
                0.001);

        assertEquals(user.getWallet().getExpensesByCategory("Food"),
                importedUser.getWallet().getExpensesByCategory("Food"),
                0.001);
    }
}
