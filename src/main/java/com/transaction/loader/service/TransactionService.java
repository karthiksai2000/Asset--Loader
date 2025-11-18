package com.transaction.loader.service;

import com.transaction.loader.model.Transaction;
import com.transaction.loader.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    // Retrieve all transactions
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    // Retrieve transaction by ID
    public Transaction getTransactionById(Long id) {
        return repository.findById(id);
    }

    // Retrieve transactions by type
    public List<Transaction> getTransactionsByType(String type) {
        return repository.findByType(type);
    }

    // Retrieve transactions by category
    public List<Transaction> getTransactionsByCategory(String category) {
        return repository.findByCategory(category);
    }
}
