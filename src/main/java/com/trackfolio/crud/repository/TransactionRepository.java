package com.trackfolio.crud.repository;

import com.trackfolio.crud.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // pass
}