package org.example.storage;

import org.example.model.Transaction;
import org.example.model.User;
import org.example.model.Wallet;
import org.example.model.Budget;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class FileStorage {

    public static void saveWallet(User user) {
        File file = new File(user.getLogin() + "_wallet.csv");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Balance: " + user.getWallet().getBalance());
            writer.newLine();

            writer.write("Transactions:");
            writer.newLine();
            for (Transaction transaction : user.getWallet().getTransactions()) {
                String formattedDate = transaction.getDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
                writer.write(transaction.getCategory() + "," + transaction.getAmount() + "," + formattedDate);
                writer.newLine();
            }

            writer.write("Budgets:");
            writer.newLine();
            for (Map.Entry<String, Budget> entry : user.getWallet().getBudgets().entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue().getLimit());
                writer.newLine();
            }

            System.out.println("Кошелек сохранен в файл " + file.getName());
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении кошелька: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void loadWallet(User user) {
        File file = new File(user.getLogin() + "_wallet.csv");

        if (!file.exists()) {
            System.out.println("Файл с кошельком не найден. Создается новый файл...");
            saveWallet(user);  // Создаем новый файл с пустым кошельком
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            Wallet wallet = user.getWallet();

            if ((line = reader.readLine()) != null) {
                double balance = parseBalance(line);
                wallet.setBalance(balance);
            }

            while ((line = reader.readLine()) != null && !line.equals("Budgets:")) {
                if (line.startsWith("Transactions:") || line.isEmpty()) continue;
                Transaction transaction = parseTransaction(line);
                if (transaction != null) {
                    wallet.addTransaction(transaction);
                }
            }

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Budgets:") || line.isEmpty()) continue;
                Budget budget = parseBudget(line);
                if (budget != null) {
                    wallet.setBudget(budget.getCategory(), budget.getLimit());
                }
            }

            recalculateBalance(wallet);
            System.out.println("Кошелек загружен из файла " + file.getName());
        } catch (IOException e) {
            System.out.println("Ошибка при загрузке кошелька: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void recalculateBalance(Wallet wallet) {
        double balance = 0;
        for (Transaction t : wallet.getTransactions()) {
            if (t.isIncome()) {
                balance += t.getAmount();
            } else {
                balance -= t.getAmount();
            }
        }
        wallet.setBalance(balance);
    }

    private static double parseBalance(String line) {
        try {
            return Double.parseDouble(line.split(":")[1].trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка при парсинге баланса: " + e.getMessage());
            return 0.0;
        }
    }

    private static Transaction parseTransaction(String line) {
        try {
            String[] transactionData = line.split(",");
            if (transactionData.length == 3) {
                String category = transactionData[0];
                double amount = Double.parseDouble(transactionData[1]);
                LocalDate date = LocalDate.parse(transactionData[2], DateTimeFormatter.ISO_LOCAL_DATE);
                return new Transaction(category, amount, false, date);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при парсинге транзакции: " + e.getMessage());
        }
        return null;
    }

    private static Budget parseBudget(String line) {
        try {
            String[] budgetData = line.split(",");
            if (budgetData.length == 2) {
                String category = budgetData[0];
                double limit = Double.parseDouble(budgetData[1]);
                return new Budget(category, limit);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при парсинге бюджета: " + e.getMessage());
        }
        return null;
    }

    public static void exportReport(User user, String filePath) {
        File file = new File(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("User: " + user.getLogin());
            writer.newLine();
            writer.write("Balance: " + user.getWallet().getBalance());
            writer.newLine();
            writer.write("Transactions:");
            writer.newLine();
            for (Transaction transaction : user.getWallet().getTransactions()) {
                String formattedDate = transaction.getDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
                writer.write(transaction.getCategory() + "," + transaction.getAmount() + "," + formattedDate);
                writer.newLine();
            }
            writer.write("Budgets:");
            writer.newLine();
            for (Map.Entry<String, Budget> entry : user.getWallet().getBudgets().entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue().getLimit());
                writer.newLine();
            }
            System.out.println("Отчет экспортирован в файл " + file.getName());
        } catch (IOException e) {
            System.out.println("Ошибка при экспорте отчета: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void importReport(User user, String filePath) {
        File file = new File(filePath);
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            Wallet wallet = user.getWallet();

            reader.readLine();

            if ((line = reader.readLine()) != null) {
                double balance = parseBalance(line);
                wallet.setBalance(balance);
            }

            while ((line = reader.readLine()) != null && !line.equals("Budgets:")) {
                if (line.startsWith("Transactions:") || line.isEmpty()) continue;
                Transaction transaction = parseTransaction(line);
                if (transaction != null) {
                    wallet.addTransaction(transaction);
                }
            }

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Budgets:") || line.isEmpty()) continue;
                Budget budget = parseBudget(line);
                if (budget != null) {
                    wallet.setBudget(budget.getCategory(), budget.getLimit());
                }
            }

            recalculateBalance(wallet);
            System.out.println("Отчет импортирован из файла " + file.getName());
        } catch (IOException e) {
            System.out.println("Ошибка при импорте отчета: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
