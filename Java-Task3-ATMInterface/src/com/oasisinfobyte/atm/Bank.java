package com.oasisinfobyte.atm;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents the bank as a whole: a registry of accounts, plus the logic
 * for operations that touch two accounts at once (transfers). Keeping
 * transfer logic here (rather than in Account) avoids one account needing
 * to know about another account's internals directly.
 */
public class Bank {

    private final Map<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getAccountId(), account);
    }

    public Account findAccount(String accountId) {
        return accounts.get(accountId);
    }

    public boolean accountExists(String accountId) {
        return accounts.containsKey(accountId);
    }

    /**
     * Transfers funds from one account to another.
     * Returns true on success, false if the sender has insufficient funds
     * or the recipient account doesn't exist.
     */
    public boolean transfer(String fromAccountId, String toAccountId, double amount) {
        Account from = accounts.get(fromAccountId);
        Account to = accounts.get(toAccountId);
        if (from == null || to == null) return false;
        if (!from.hasSufficientFunds(amount)) return false;

        from.recordTransferOut(amount, "Transfer to " + toAccountId);
        to.recordTransferIn(amount, "Transfer from " + fromAccountId);
        return true;
    }
}
