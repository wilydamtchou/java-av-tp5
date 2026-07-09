package com.m2i.model;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class Compte {
	public static double DEFAULT_CR_BALANCE = 0;
	public static double DEFAULT_EP_BALANCE = 100;
    protected String id;
    protected String clientId;
    protected TypeCompte type;
    protected double balance;
    protected LocalDate dateOuverture;
    protected List<Transaction> transactions;

    public Compte(String id, String clientId, TypeCompte type, double balance, LocalDate dateOuverture) {
        this.id = id;
        this.clientId = clientId;
        this.type = type;
        this.balance = balance;
        this.dateOuverture = dateOuverture;
    }
    
    public Compte(String id, String clientId, TypeCompte type, LocalDate dateOuverture) {
        this.id = id;
        this.clientId = clientId;
        this.type = type;
        this.balance = getDefaultBalance();
        this.dateOuverture = dateOuverture;
    }

    // Getters
    public String getId() { return id; }
    public String getClientId() { return clientId; }
    public TypeCompte getType() { return type; }
    public double getBalance() { return balance; }
    public LocalDate getDateOuverture() { return dateOuverture; }

    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }

    @Override
    public String toString() {
        return String.format("Compte{id='%s', type='%s', balance=%.2f, dateOuverture=%s}",
                id, type, balance, dateOuverture);
    }
    
    public Period getAnciennete() {
    	return Period.between(dateOuverture, LocalDate.now());
    }
    
	public String getDateOuvertureFormatee() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);
		return dateOuverture.format(formatter);
	}

	public double getDefaultBalance() {
		return switch(type)  {
			case COURANT -> DEFAULT_CR_BALANCE;
			case EPARGNE -> DEFAULT_EP_BALANCE;
		};
	}

}
