package com.higor.financialcontrolapi.repository;

import com.higor.financialcontrolapi.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}