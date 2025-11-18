package com.transaction.loader.model;

import java.time.LocalDate;

public class Transaction {
    private Long id;
    private Double amount;
    private String type;       // e.g., credit, debit
    private LocalDate date;
    private String category;   // e.g., groceries, bills, investments

    public Transaction(Long id, Double amount, String type, LocalDate date, String category) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.category = category;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
