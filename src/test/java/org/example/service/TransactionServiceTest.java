package org.example.service;

import org.example.model.Transaction;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionServiceTest {

    @Test
    void filterByCategory_ShouldReturnCorrectTransactions() {
        Transaction t1 = new Transaction("Еда", 100, false, LocalDate.now());
        Transaction t2 = new Transaction("Транспорт", 50, false, LocalDate.now());

        TransactionService ts = new TransactionService();
        List<Transaction> filtered = ts.filterByCategory(List.of(t1, t2), List.of("Еда"));

        assertEquals(1, filtered.size());
        assertEquals("Еда", filtered.get(0).getCategory());
    }

    @Test
    void filterByPeriod_ShouldReturnOnlyWithinRange() {
        Transaction t1 = new Transaction("Еда", 100, false, LocalDate.of(2024,1,1));
        Transaction t2 = new Transaction("Еда", 50, false, LocalDate.of(2024,3,1));
        TransactionService ts = new TransactionService();

        List<Transaction> filtered = ts.filterByPeriod(List.of(t1, t2),
                LocalDate.of(2024,2,1),
                LocalDate.of(2024,12,31));

        assertEquals(1, filtered.size());
        assertEquals(50, filtered.get(0).getAmount());
    }
}
