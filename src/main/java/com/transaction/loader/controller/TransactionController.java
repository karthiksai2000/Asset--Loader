package com.transaction.loader.controller;

import com.transaction.loader.model.Transaction;
import com.transaction.loader.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    // 1. List all transactions
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return service.getAllTransactions();
    }

    // 2. View details of a specific transaction
    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return service.getTransactionById(id);
    }

    // 3. Search transactions by type
    @GetMapping("/search")
    public List<Transaction> getTransactionsByType(@RequestParam String type) {
        return service.getTransactionsByType(type);
    }

    // 4. Filter transactions by category
    @GetMapping("/category/{category}")
    public List<Transaction> getTransactionsByCategory(@PathVariable String category) {
        return service.getTransactionsByCategory(category);
    }
}
