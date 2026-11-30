
package com.finance.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.finance.exception.InvalidAmountException;
import com.finance.model.Goal;
import com.finance.model.Transaction;

class FinanceServiceTest {

    private final FinanceService service = new FinanceService();

    @Test
    void transactionKeepsExactDecimalAmount() {
        Transaction t = new Transaction(
                1, 1, "Food", new BigDecimal("10.01"),
                LocalDate.now(), "test");

        assertEquals(new BigDecimal("10.01"), t.getAmount());
    }

    @Test
    void rejectsZeroAndNegativeTransactionAmounts() {
        for (String amount : new String[]{"0.00", "-0.01"}) {
            assertThrows(InvalidAmountException.class,
                    () -> FinanceService.validateMoney(
                            new BigDecimal(amount), "Transaction"));
        }
    }

    @Test
    void rejectsNullTransactionAmount() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateMoney(null, "Transaction"));
    }

    @Test
    void acceptsMaximumValidAmount() {
        assertDoesNotThrow(() ->
                FinanceService.validateMoney(
                        new BigDecimal("9999999999.99"), "Transaction"));
    }

    @Test
    void rejectsAmountAboveMaximum() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateMoney(
                        new BigDecimal("10000000000.00"), "Transaction"));
    }

    @Test
    void rejectsMoreThanTwoDecimalPlaces() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateMoney(
                        new BigDecimal("10.001"), "Transaction"));
    }

    @Test
    void acceptsBudgetAmountAtBoundary() {
        assertDoesNotThrow(() ->
                FinanceService.validateMoney(
                        new BigDecimal("100.00"), "Budget"));
    }

    @Test
    void rejectsInvalidBudgetAmount() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateMoney(
                        new BigDecimal("-100.00"), "Budget"));
    }

    @Test
    void acceptsZeroSavedAmount() {
        assertDoesNotThrow(() ->
                FinanceService.validateSavedAmount(
                        new BigDecimal("0.00"),
                        new BigDecimal("100.00")));
    }

    @Test
    void acceptsSavedAmountEqualToTarget() {
        assertDoesNotThrow(() ->
                FinanceService.validateSavedAmount(
                        new BigDecimal("100.00"),
                        new BigDecimal("100.00")));
    }

    @Test
    void rejectsSavedAmountAboveTarget() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateSavedAmount(
                        new BigDecimal("100.01"),
                        new BigDecimal("100.00")));
    }

    @Test
    void rejectsNegativeSavedAmount() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateSavedAmount(
                        new BigDecimal("-0.01"),
                        new BigDecimal("100.00")));
    }

    @Test
    void rejectsNullSavedAmount() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateSavedAmount(
                        null, new BigDecimal("100.00")));
    }

    @Test
    void rejectsSavedAmountWithMoreThanTwoDecimals() {
        assertThrows(InvalidAmountException.class,
                () -> FinanceService.validateSavedAmount(
                        new BigDecimal("10.001"),
                        new BigDecimal("100.00")));
    }

    @Test
    void goalProgressUsesDecimalValues() {
        Goal goal = new Goal(
                1, 1, "Trip",
                new BigDecimal("3.00"),
                new BigDecimal("1.00"),
                LocalDate.now());

        assertEquals(33.33, goal.getProgress(), 0.001);
    }
}
