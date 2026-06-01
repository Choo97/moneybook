package com.example.moneybook.repository;

import java.util.List;
import com.example.moneybook.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findAllByOrderByTransactionDateDescIdDesc();
}
