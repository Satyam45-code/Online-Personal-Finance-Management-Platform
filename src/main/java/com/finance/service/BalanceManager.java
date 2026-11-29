package com.finance.service;

import java.math.BigDecimal;
import java.util.Objects;

/** Thread-safe exact decimal accumulator for financial balances. */
public class BalanceManager {
    private BigDecimal balance = BigDecimal.ZERO;

    public synchronized void updateBalance(BigDecimal amount) {
        balance = balance.add(Objects.requireNonNull(amount, "amount"));
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }
}
