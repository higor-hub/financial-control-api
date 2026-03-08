package com.higor.financialcontrolapi.dto;

import com.higor.financialcontrolapi.enums.TransactionType;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class TransactionDTO {

    @NotNull
    private String description;

    @NotNull
    private BigDecimal amount;

    @NotNull
    private TransactionType type;

    public TransactionDTO() {
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }
}