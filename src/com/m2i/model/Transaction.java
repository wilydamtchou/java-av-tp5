package com.m2i.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Transaction {
    private String id;
    private String accountId;
    private TypeTransaction type;
    private double amount;
    private LocalDateTime date;
    
    public Transaction(String id, String accountId, TypeTransaction type, double amount, String dateStr) {
    	this(accountId, type, amount, dateStr);
    	this.id = id;
    }
    
    public Transaction(String accountId, TypeTransaction type, double amount, String dateStr) {
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    public Transaction(String id, String accountId, TypeTransaction type, double amount, LocalDateTime date) {
        this.id = id;
    	this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }
    
    // Getters
    public String getId() { return id; }
    public String getAccountId() { return accountId; }
    public TypeTransaction getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }

    // Tâche 3 : Formatage des dates avec DateTimeFormatter
    public String getDateFormatee() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);
        return date.format(formatter);
    }
}
