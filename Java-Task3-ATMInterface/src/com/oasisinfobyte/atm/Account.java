package com.oasisinfobyte.atm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a single bank account. Fields are private with controlled
 * access through methods (encapsulation) — balance can only ever change
 * through deposit()/withdraw(), never set directly, so every change is
 * guaranteed to be logged as a Transaction.
 */
public class Account {

    private final String accountId;
    private final String pin;
    private final String holderName;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    public Account(String accountId, String pin, String holderName, double openingBalance) {
        this.accountId = accountId;
        this.pin = pin;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public boolean authenticate(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public String getAccountId() { return accountId; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    /** Read-only view of the transaction history, newest first is handled by the caller. */
    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public void deposit(double amount, String description) {
        balance += amount;
        history.add(new Transaction(Transaction.Type.DEPOSIT, amount, description));
    }

    /** Returns true if the withdrawal succeeded, false if funds were insufficient. */
    public boolean withdraw(double amount, String description) {
        if (amount > balance) return false;
        balance -= amount;
        history.add(new Transaction(Transaction.Type.WITHDRAWAL, amount, description));
        return true;
    }

    public void recordTransferOut(double amount, String description) {
        balance -= amount;
        history.add(new Transaction(Transaction.Type.TRANSFER_OUT, amount, description));
    }

    public void recordTransferIn(double amount, String description) {
        balance += amount;
        history.add(new Transaction(Transaction.Type.TRANSFER_IN, amount, description));
    }

    public boolean hasSufficientFunds(double amount) {
        return balance >= amount;
    }
}
