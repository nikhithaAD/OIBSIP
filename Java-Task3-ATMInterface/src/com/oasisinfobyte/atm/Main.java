package com.oasisinfobyte.atm;

import java.util.Scanner;

/**
 * Application entry point.
 * OASIS INFOBYTE - OIBSIP - Java Development Track
 * Task 3: ATM Interface
 *
 * Sets up a small in-memory Bank with a couple of demo accounts (so the
 * Transfer feature has a real second account to send money to), then
 * starts an ATM session.
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Demo accounts. Use these credentials when running the app:
        //   User ID: 1001   PIN: 1234   (Aditi Sharma, opening balance ₹50,000)
        //   User ID: 1002   PIN: 5678   (Rahul Verma,  opening balance ₹30,000)
        bank.addAccount(new Account("1001", "1234", "Aditi Sharma", 50000.0));
        bank.addAccount(new Account("1002", "5678", "Rahul Verma", 30000.0));

        try (Scanner scanner = new Scanner(System.in)) {
            ATM atm = new ATM(bank, scanner);
            atm.start();
        }
    }
}
