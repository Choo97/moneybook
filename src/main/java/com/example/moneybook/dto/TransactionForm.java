package com.example.moneybook.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import com.example.moneybook.domain.Transaction;
import com.example.moneybook.domain.TransactionType;
import org.springframework.format.annotation.DateTimeFormat;

public class TransactionForm {

    @NotNull
    private TransactionType type = TransactionType.EXPENSE;

    @NotBlank
    private String title;

    @NotBlank
    private String category;

    @NotNull
    @DecimalMin("1")
    private BigDecimal amount;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate transactionDate = LocalDate.now();

    public static TransactionForm from(Transaction transaction) {
        TransactionForm form = new TransactionForm();
        form.setType(transaction.getType());
        form.setTitle(transaction.getTitle());
        form.setCategory(transaction.getCategory());
        form.setAmount(transaction.getAmount());
        form.setTransactionDate(transaction.getTransactionDate());
        return form;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }
}
