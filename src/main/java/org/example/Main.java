package org.example;

import org.example.model.User;
import org.example.service.UserService;
import org.example.service.WalletService;
import org.example.storage.FileStorage;
import org.example.util.InputValidator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        User currentUser = null;
        WalletService walletService = null;

        System.out.println("Добро пожаловать в MyFinance");

        while (true) {
            if (currentUser == null) {
                System.out.println("\n1 - Войти\n2 - Регистрация\n0 - Выход");
                System.out.print("Выберите команду: ");
                String cmd = scanner.nextLine();

                switch (cmd) {
                    case "1":
                        System.out.print("Логин: ");
                        String login = scanner.nextLine();
                        System.out.print("Пароль: ");
                        String pass = scanner.nextLine();
                        currentUser = userService.login(login, pass);
                        if (currentUser != null) {
                            walletService = new WalletService(currentUser.getWallet());
                            FileStorage.loadWallet(currentUser);
                            System.out.println("Вход выполнен успешно!\n");
                        } else {
                            System.out.println("Ошибка: неверный логин или пароль.");
                        }
                        break;

                    case "2":
                        System.out.print("Логин: ");
                        String newLogin = scanner.nextLine();
                        System.out.print("Пароль: ");
                        String newPass = scanner.nextLine();
                        if (userService.register(newLogin, newPass)) {
                            System.out.println("Регистрация успешна! Теперь войдите в систему.");
                        } else {
                            System.out.println("Ошибка: пользователь с таким логином уже существует.");
                        }
                        break;

                    case "0":
                        System.out.println("Выход из программы...");
                        return;

                    default:
                        System.out.println("Неизвестная команда. Введите 1, 2 или 0.");
                }
            } else {
                // CLI пользователя
                System.out.println("\n=== Главное меню ===");
                System.out.println("1 - Добавить доход");
                System.out.println("2 - Добавить расход");
                System.out.println("3 - Установить бюджет");
                System.out.println("4 - Просмотр статистики");
                System.out.println("5 - Экспорт отчета");
                System.out.println("6 - Импорт отчета");
                System.out.println("7 - Help");
                System.out.println("0 - Выйти");

                System.out.print("Выберите команду: ");
                String cmd = scanner.nextLine();

                switch (cmd) {
                    case "1":
                        System.out.print("Сумма дохода: ");
                        String incomeStr = scanner.nextLine();
                        if (!InputValidator.isValidNumber(incomeStr)) {
                            System.out.println("Ошибка: введите корректное число.");
                            break;
                        }
                        double income = Double.parseDouble(incomeStr);

                        System.out.print("Категория дохода: ");
                        String incomeCat = scanner.nextLine();
                        if (!InputValidator.isNotEmpty(incomeCat)) {
                            System.out.println("Ошибка: категория не может быть пустой.");
                            break;
                        }

                        walletService.addIncome(income, incomeCat);
                        System.out.println("Доход добавлен успешно!");
                        break;

                    case "2":
                        System.out.print("Сумма расхода: ");
                        String expenseStr = scanner.nextLine();
                        if (!InputValidator.isValidNumber(expenseStr)) {
                            System.out.println("Ошибка: введите корректное число.");
                            break;
                        }
                        double expense = Double.parseDouble(expenseStr);

                        System.out.print("Категория расхода: ");
                        String expenseCat = scanner.nextLine();
                        if (!InputValidator.isNotEmpty(expenseCat)) {
                            System.out.println("Ошибка: категория не может быть пустой.");
                            break;
                        }

                        walletService.addExpense(expense, expenseCat);
                        System.out.println("Расход добавлен успешно!");
                        break;

                    case "3":
                        System.out.print("Категория бюджета: ");
                        String budgetCat = scanner.nextLine();
                        if (!InputValidator.isNotEmpty(budgetCat)) {
                            System.out.println("Ошибка: категория не может быть пустой.");
                            break;
                        }

                        System.out.print("Лимит бюджета: ");
                        String limitStr = scanner.nextLine();
                        if (!InputValidator.isValidNumber(limitStr)) {
                            System.out.println("Ошибка: введите корректное число.");
                            break;
                        }
                        double limit = Double.parseDouble(limitStr);

                        walletService.setBudget(budgetCat, limit);
                        System.out.println("Бюджет установлен успешно!");
                        break;

                    case "4":
                        System.out.println("\n=== Статистика кошелька ===");
                        walletService.printSummary();
                        break;

                    case "5":
                        System.out.print("Имя файла для экспорта: ");
                        String exportFile = scanner.nextLine();
                        FileStorage.exportReport(currentUser, exportFile);
                        System.out.println("Отчет экспортирован в " + exportFile);
                        break;

                    case "6":
                        System.out.print("Имя файла для импорта: ");
                        String importFile = scanner.nextLine();
                        FileStorage.importReport(currentUser, importFile);
                        System.out.println("Отчет импортирован из " + importFile);
                        break;

                    case "7":
                        printHelp();
                        break;

                    case "0":
                        FileStorage.saveWallet(currentUser);
                        System.out.println("Выход из аккаунта " + currentUser.getLogin());
                        currentUser = null;
                        walletService = null;
                        break;

                    default:
                        System.out.println("Неизвестная команда. Введите число от 0 до 7.");
                }
            }
        }
    }

    private static void printHelp() {
        System.out.println("\n=== Помощь ===");
        System.out.println("1 - Добавить доход: введите сумму и категорию дохода");
        System.out.println("2 - Добавить расход: введите сумму и категорию расхода");
        System.out.println("3 - Установить бюджет: задайте лимит для категории");
        System.out.println("4 - Просмотр статистики: баланс и потрачено по категориям");
        System.out.println("5 - Экспорт отчета: сохранение данных в CSV");
        System.out.println("6 - Импорт отчета: загрузка данных из CSV");
        System.out.println("7 - Help: вывод справки");
        System.out.println("0 - Выйти: выйти из аккаунта или завершить программу");
    }
}
