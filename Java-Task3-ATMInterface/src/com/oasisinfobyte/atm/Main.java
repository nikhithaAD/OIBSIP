package com.oasisinfobyte.atm;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        
        bank.addAccount(new Account("1001", "1234", "Aditi Sharma", 50000.0));
        bank.addAccount(new Account("1002", "5678", "Rahul Verma", 30000.0));

        try (Scanner scanner = new Scanner(System.in)) {
            ATM atm = new ATM(bank, scanner);
            atm.start();
        }
    }
}
