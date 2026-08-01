package com.oasisinfobyte.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single banking transaction (deposit, withdrawal, or transfer).
 * Immutable once created — a new Transaction object is made for every
 * operation and stored in an account's history.
 */
public class Transaction {

    public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER_OUT, TRANSFER_IN }

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final Type type;
    private final double amount;
    private final String description;
    private final LocalDateTime timestamp;

    public Transaction(Type type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public Type getType() { return type; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getTimestamp() { return timestamp; }

    /** Formats the transaction as a single readable line for the history screen. */
    public String toLogLine() {
        String sign = (type == Type.DEPOSIT || type == Type.TRANSFER_IN) ? "+" : "-";
        return String.format("[%s]  %-14s  %s\u20b9%,.2f   %s",
                timestamp.format(FORMAT), type, sign, amount, description);
    }
}
