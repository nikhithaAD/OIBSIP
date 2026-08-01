package com.oasisinfobyte.atm;

import java.util.HashMap;
import java.util.Map;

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
