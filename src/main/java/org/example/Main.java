package org.example;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("=== ATM Simulation ===");
        System.out.print("Enter account id: ");
        int id = readInt(scanner);
        System.out.print("Enter initial balance: ");
        double balance = readDouble(scanner);
        Account account = new Account(id, balance);

        System.out.print("Set annual interest rate (percent, e.g., 4.5): ");
        Account.setAnnualInterestRate(readDouble(scanner));

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1) Balance");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) Monthly interest");
            System.out.println("5) Account created date");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            int choice = readInt(scanner);
            try {
                switch (choice) {
                    case 1:
                        System.out.printf("Balance: %.2f%n", account.getBalance());
                        break;
                    case 2:
                        System.out.print("Amount to deposit: ");
                        account.deposit(readDouble(scanner));
                        System.out.println("Deposited.");
                        break;
                    case 3:
                        System.out.print("Amount to withdraw: ");
                        account.withdraw(readDouble(scanner));
                        System.out.println("Withdrawn.");
                        break;
                    case 4:
                        System.out.printf("Monthly interest: %.2f%n", account.getMonthlyInterest());
                        break;
                    case 5:
                        System.out.println("Created: " + account.getDateCreated());
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Unknown option");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    private static int readInt(java.util.Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static double readDouble(java.util.Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}