package com.example.moneybook.service;

import java.math.BigDecimal;
import java.util.List;
import com.example.moneybook.domain.Transaction;
import com.example.moneybook.domain.TransactionType;
import com.example.moneybook.dto.TransactionForm;
import com.example.moneybook.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Transactional(readOnly = true)
    public List<Transaction> findAll() {
        return transactionRepository.findAllByOrderByTransactionDateDescIdDesc();
    }

    @Transactional(readOnly = true)
    public Transaction findById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found: " + id));
    }

    @Transactional
    public void create(TransactionForm form) {
        Transaction transaction = new Transaction(
                form.getType(),
                form.getTitle(),
                form.getCategory(),
                form.getAmount(),
                form.getTransactionDate()
        );
        transactionRepository.save(transaction);
    }

    @Transactional
    public void update(Long id, TransactionForm form) {
        Transaction transaction = findById(id);
        transaction.update(
                form.getType(),
                form.getTitle(),
                form.getCategory(),
                form.getAmount(),
                form.getTransactionDate()
        );
    }

    @Transactional(readOnly = true)
    public TransactionSummary summarize() {
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;

        for (Transaction transaction : transactionRepository.findAll()) {
            if (transaction.getType() == TransactionType.INCOME) {
                income = income.add(transaction.getAmount());
            } else {
                expense = expense.add(transaction.getAmount());
            }
        }

        return new TransactionSummary(income, expense);
    }
}
