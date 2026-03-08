package com.higor.financialcontrolapi.controller;

import com.higor.financialcontrolapi.dto.TransactionDTO;
import com.higor.financialcontrolapi.model.Transaction;
import com.higor.financialcontrolapi.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction create(@Valid @RequestBody TransactionDTO dto) {

        Transaction transaction = new Transaction();

        transaction.setDescription(dto.getDescription());
        transaction.setAmount(dto.getAmount());
        transaction.setType(dto.getType());

        return service.save(transaction);
    }

    @GetMapping
    public List<Transaction> list() {
        return service.findAll();
    }

    @GetMapping("/balance")
    public double balance() {
        return service.getBalance();
    }
}