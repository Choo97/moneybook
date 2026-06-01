package com.example.moneybook.service;

import java.math.BigDecimal;

public class TransactionSummary {

    private final BigDecimal income;
    private final BigDecimal expense;

    public TransactionSummary(BigDecimal income, BigDecimal expense) {
        this.income = income;
        this.expense = expense;
    }

    public BigDecimal getIncome() {
        return income;
    }

    public BigDecimal getExpense() {
        return expense;
    }

    public BigDecimal getBalance() {
        return income.subtract(expense);
    }
}
