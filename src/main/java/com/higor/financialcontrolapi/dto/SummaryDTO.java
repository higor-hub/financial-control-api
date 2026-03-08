package com.higor.financialcontrolapi.dto;

import java.math.BigDecimal;

public class SummaryDTO {

    private BigDecimal income;
    private BigDecimal expense;
    private BigDecimal balance;

    public SummaryDTO(BigDecimal income, BigDecimal expense, BigDecimal balance) {
        this.income = income;
        this.expense = expense;
        this.balance = balance;
    }

    public BigDecimal getIncome() {
        return income;
    }

    public BigDecimal getExpense() {
        return expense;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}