package com.higor.financialcontrolapi.service;

import com.higor.financialcontrolapi.model.Transaction;
import com.higor.financialcontrolapi.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction save(Transaction transaction) {
        return repository.save(transaction);
    }

    public List<Transaction> findAll() {
        return repository.findAll();
    }

    public double getBalance() {

        double balance = 0;

        for (Transaction t : repository.findAll()) {

            if (t.getType().name().equals("INCOME")) {
                balance += t.getAmount().doubleValue();
            } else {
                balance -= t.getAmount().doubleValue();
            }

        }

        return balance;
    }

}