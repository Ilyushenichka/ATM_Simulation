package org.example;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // ДЕМО по первому требованию ТЗ
        System.out.println("=== Демо по ТЗ: один счет ===");
        Account.setAnnualInterestRate(6.5);
        Account demo = new Account(1155, 300_000);
        System.out.println("Создан счет c ID=1155, балансом 300000.00 руб., годовой ставкой 6.5%.");
        try {
            demo.withdraw(16_500);
            demo.deposit(50_000);
        } catch (IllegalArgumentException e) {
            // на всякий случай, но по ТЗ суммы корректные
        }
        System.out.printf("Баланс: %.2f руб.%n", demo.getBalance());
        System.out.printf("Ежемесячные проценты: %.2f руб.%n", demo.getMonthlyInterest());
        System.out.println("Дата создания счета: " + demo.getDateCreated());

        // Режим банкомата с 10 счетами
        System.out.println();
        System.out.println("=== Банкомат: 10 счетов (ID 0..9) ===");
        Account[] accounts = new Account[10];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(i, 10_000);
        }

        while (true) {
            int id = promptForId(scanner);
            Account current = accounts[id];
            boolean inMenu = true;
            while (inMenu) {
                System.out.println();
                System.out.println("Главное меню для счета ID " + id + ":");
                System.out.println("1) Показать баланс");
                System.out.println("2) Снять со счета");
                System.out.println("3) Внести на счет");
                System.out.println("4) Выход в выбор ID");
                System.out.print("Выберите пункт: ");
                int choice = readInt(scanner);
                try {
                    switch (choice) {
                        case 1:
                            System.out.printf("Текущий баланс: %.2f руб.%n", current.getBalance());
                            break;
                        case 2:
                            System.out.print("Сумма для снятия: ");
                            current.withdraw(readDouble(scanner));
                            System.out.println("Операция выполнена: снятие успешно.");
                            break;
                        case 3:
                            System.out.print("Сумма для внесения: ");
                            current.deposit(readDouble(scanner));
                            System.out.println("Операция выполнена: пополнение успешно.");
                            break;
                        case 4:
                            inMenu = false;
                            break;
                        default:
                            System.out.println("Неизвестный пункт меню.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Ошибка: " + ex.getMessage());
                }
            }
        }
    }

    private static int readInt(java.util.Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите корректное целое число: ");
            }
        }
    }

    private static double readDouble(java.util.Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите корректное число: ");
            }
        }
    }

    private static int promptForId(java.util.Scanner scanner) {
        while (true) {
            System.out.print("Введите ID счета (0..9): ");
            int id = readInt(scanner);
            if (id >= 0 && id <= 9) {
                return id;
            }
            System.out.println("Некорректный ID. Повторите ввод.");
        }
    }
}