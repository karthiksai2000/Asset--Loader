package com.transaction.loader.repository;

import com.transaction.loader.model.Transaction;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class TransactionRepository {
    private List<Transaction> transactions = new ArrayList<>();

    @PostConstruct
    public void init() {
        transactions.add(new Transaction(1L, 500.0, "credit", LocalDate.of(2025, 10, 1), "salary"));
        transactions.add(new Transaction(2L, 200.0, "debit", LocalDate.of(2025, 10, 2), "groceries"));
        transactions.add(new Transaction(3L, 100.0, "debit", LocalDate.of(2025, 10, 3), "bills"));
        transactions.add(new Transaction(4L, 300.0, "credit", LocalDate.of(2025, 10, 4), "investment"));
        transactions.add(new Transaction(5L, 50.0, "debit", LocalDate.of(2025, 10, 5), "entertainment"));
    }

    public List<Transaction> findAll() {
        return transactions;
    }

    public Transaction findById(Long id) {
        return transactions.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Transaction> findByType(String type) {
        return transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    public List<Transaction> findByCategory(String category) {
        return transactions.stream()
                .filter(t -> t.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
}
