package org.example.service;

import org.example.model.Transaction;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionService {
    public List<Transaction> filterByCategory(List<Transaction> transactions, List<String> categories) {
        return transactions.stream()
                .filter(t -> categories.contains(t.getCategory()))
                .collect(Collectors.toList());
    }

    public List<Transaction> filterByPeriod(List<Transaction> transactions, LocalDate start, LocalDate end) {
        return transactions.stream()
                .filter(t -> !t.getDate().isBefore(start) && !t.getDate().isAfter(end))
                .collect(Collectors.toList());
    }
}
