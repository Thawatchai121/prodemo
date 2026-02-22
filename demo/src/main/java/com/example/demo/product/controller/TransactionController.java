package com.example.demo.product.controller;

import com.example.demo.product.entity.TransactionEntity;
import com.example.demo.product.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionRepository transactionRepository;

    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @GetMapping
    public List<TransactionEntity> getAllTransactions() {
        return transactionRepository.findAll();
    }
}