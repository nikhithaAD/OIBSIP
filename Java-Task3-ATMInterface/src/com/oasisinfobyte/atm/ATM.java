package com.oasisinfobyte.atm;

import java.util.List;
import java.util.Scanner;

/**
 * Drives the user-facing session: login (max 3 attempts), then the main
 * menu loop (transaction history, withdraw, deposit, transfer, quit).
 * Delegates all data operations to Bank/Account so this class only
 * handles console I/O and menu flow.
 */
public class ATM {

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private final Bank bank;
    private final Scanner scanner;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
    }

    /**
     * Reads a line of input safely. If the input stream is unexpectedly
     * closed or interrupted (which can happen in some terminal setups,
     * e.g. clicking inside a Windows terminal while it's running), this
     * exits the program cleanly with a friendly message instead of
     * throwing NoSuchElementException.
     */
    private String safeReadLine() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            ConsoleUI.error("Input was interrupted. Session ended.");
            ConsoleUI.info("Tip: avoid clicking inside the terminal while the program is running.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    /** Runs the full login-then-menu session. Returns when the user logs out or is locked out. */
    public void start() {
        ConsoleUI.printBanner();
        Account account = login();
        if (account == null) {
            ConsoleUI.error("Too many incorrect attempts. Access denied.");
            System.out.println();
            return;
        }
        runMenu(account);
    }

    private Account login() {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            System.out.print(ConsoleUI.WHITE + "\nEnter User ID: " + ConsoleUI.RESET);
            String id = safeReadLine();
            System.out.print(ConsoleUI.WHITE + "Enter PIN: " + ConsoleUI.RESET);
            String pin = safeReadLine();

            Account account = bank.findAccount(id);
            if (account != null && account.authenticate(pin)) {
                ConsoleUI.success("Login successful. Welcome, " + account.getHolderName() + "!");
                return account;
            }

            int remaining = MAX_LOGIN_ATTEMPTS - attempt;
            if (remaining > 0) {
                ConsoleUI.error("Incorrect User ID or PIN. Attempts remaining: " + remaining);
            }
        }
        return null;
    }

    private void runMenu(Account account) {
        boolean running = true;
        while (running) {
            printMenu(account);
            System.out.print(ConsoleUI.WHITE + "Choose an option (1-5): " + ConsoleUI.RESET);
            String choice = safeReadLine();

            switch (choice) {
                case "1" -> showTransactionHistory(account);
                case "2" -> handleWithdraw(account);
                case "3" -> handleDeposit(account);
                case "4" -> handleTransfer(account);
                case "5" -> {
                    ConsoleUI.title("Thank you for banking with Oasis Infobyte!");
                    System.out.println(ConsoleUI.GREY + "Goodbye, " + account.getHolderName() + ". Have a great day." + ConsoleUI.RESET + "\n");
                    running = false;
                }
                default -> ConsoleUI.error("Invalid option. Please choose 1-5.");
            }
        }
    }

    private void printMenu(Account account) {
        System.out.println();
        ConsoleUI.thinLine();
        System.out.printf("%sAccount: %s   |   Balance: \u20b9%,.2f%s%n",
                ConsoleUI.CYAN, account.getAccountId(), account.getBalance(), ConsoleUI.RESET);
        ConsoleUI.thinLine();
        System.out.println("1. Transaction History");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer");
        System.out.println("5. Quit");
        ConsoleUI.thinLine();
    }

    private void showTransactionHistory(Account account) {
        ConsoleUI.title("TRANSACTION HISTORY");
        List<Transaction> history = account.getHistory();
        if (history.isEmpty()) {
            ConsoleUI.info("No transactions yet this session.");
        } else {
            for (Transaction t : history) {
                System.out.println(t.toLogLine());
            }
        }
        ConsoleUI.line();
    }

    private void handleWithdraw(Account account) {
        ConsoleUI.title("WITHDRAW");
        double amount = promptAmount("Enter amount to withdraw: \u20b9");
        if (amount <= 0) {
            ConsoleUI.error("Enter a valid positive amount.");
            return;
        }
        if (!account.hasSufficientFunds(amount)) {
            ConsoleUI.error("Insufficient Funds. Current balance: \u20b9" + String.format("%,.2f", account.getBalance()));
            return;
        }
        account.withdraw(amount, "ATM withdrawal");
        ConsoleUI.success(String.format("Withdrawal successful. New balance: \u20b9%,.2f", account.getBalance()));
    }

    private void handleDeposit(Account account) {
        ConsoleUI.title("DEPOSIT");
        double amount = promptAmount("Enter amount to deposit: \u20b9");
        if (amount <= 0) {
            ConsoleUI.error("Enter a valid positive amount.");
            return;
        }
        account.deposit(amount, "ATM deposit");
        ConsoleUI.success(String.format("Deposit successful. New balance: \u20b9%,.2f", account.getBalance()));
    }

    private void handleTransfer(Account account) {
        ConsoleUI.title("TRANSFER");
        System.out.print("Enter recipient Account ID: ");
        String recipientId = safeReadLine();

        if (recipientId.equals(account.getAccountId())) {
            ConsoleUI.error("You cannot transfer to your own account.");
            return;
        }
        if (!bank.accountExists(recipientId)) {
            ConsoleUI.error("Recipient account not found: " + recipientId);
            return;
        }

        double amount = promptAmount("Enter amount to transfer: \u20b9");
        if (amount <= 0) {
            ConsoleUI.error("Enter a valid positive amount.");
            return;
        }
        if (!account.hasSufficientFunds(amount)) {
            ConsoleUI.error("Insufficient Funds. Current balance: \u20b9" + String.format("%,.2f", account.getBalance()));
            return;
        }

        boolean ok = bank.transfer(account.getAccountId(), recipientId, amount);
        if (ok) {
            ConsoleUI.success(String.format("Transfer successful. New balance: \u20b9%,.2f", account.getBalance()));
        } else {
            ConsoleUI.error("Transfer failed. Please try again.");
        }
    }

    private double promptAmount(String prompt) {
        System.out.print(prompt);
        String input = safeReadLine();
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
