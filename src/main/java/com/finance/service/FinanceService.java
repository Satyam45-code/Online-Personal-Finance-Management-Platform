
package com.finance.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.finance.dao.BudgetDAO;
import com.finance.dao.GoalDAO;
import com.finance.exception.InvalidAmountException;
import com.finance.interfaces.FinanceOperations;
import com.finance.model.Budget;
import com.finance.model.Goal;
import com.finance.model.Transaction;

public class FinanceService implements FinanceOperations {

    private static final BigDecimal MAX_AMOUNT =
            new BigDecimal("9999999999.99");

    private final TransactionService transactionService =
            new TransactionService();

    // Package-private so JUnit tests can verify boundaries without database access.
    static void validateMoney(BigDecimal amount, String field)
            throws InvalidAmountException {

        if (amount == null || amount.signum() <= 0) {
            throw new InvalidAmountException(
                    field + " must be greater than zero.");
        }

        try {
            amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new InvalidAmountException(
                    field + " can have at most two decimal places.");
        }

        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new InvalidAmountException(
                    field + " exceeds the supported limit.");
        }
    }

    // Saved amount may be zero, unlike a transaction or target.
    static void validateSavedAmount(BigDecimal saved, BigDecimal target)
            throws InvalidAmountException {

        if (saved == null || saved.signum() < 0) {
            throw new InvalidAmountException(
                    "Saved amount cannot be null or negative.");
        }

        try {
            saved.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new InvalidAmountException(
                    "Saved amount can have at most two decimal places.");
        }

        if (saved.compareTo(target) > 0) {
            throw new InvalidAmountException(
                    "Saved amount cannot exceed the goal target.");
        }
    }

    @Override
    public void addTransaction(Transaction transaction) throws Exception {
        validateMoney(transaction.getAmount(), "Transaction amount");
        transactionService.save(transaction);
    }

    @Override
    public void addBudget(Budget budget) throws Exception {
        validateMoney(budget.getAmount(), "Budget amount");
        new BudgetDAO().save(budget);
    }

    @Override
    public void addGoal(Goal goal) throws Exception {
        validateMoney(goal.getTargetAmount(), "Goal target");
        validateSavedAmount(
                goal.getSavedAmount(), goal.getTargetAmount());

        new GoalDAO().save(goal);
    }
}
