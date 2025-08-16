package com.example.group34_cse213finalprojectfolder_2220851_2031035_retail_banking.id2031035;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String accountNumber;
    private String accountType;
    private double balance;
    private LocalDate openingDate;
    private Customer customer;
    private List<Transaction> transactions;

    public Account(String accountNumber, String accountType, double balance, Customer customer) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.customer = customer;
        this.openingDate = LocalDate.now();
        this.transactions = new ArrayList<>();
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountType() {
        return accountType;
    }
    public double getBalance() {
        return balance;
    }
    public LocalDate getOpeningDate() {
        return openingDate;
    }
    public Customer getCustomer() {
        return customer;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount, this));
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", -amount, this));
            return true;
        }
        return false;
    }
    public boolean transfer(Account recipient, double amount) {
        if (withdraw(amount)) {
            recipient.deposit(amount);
            transactions.add(new Transaction("Transfer to " + recipient.getAccountNumber(), -amount, this));
            recipient.getTransactions().add(new Transaction("Transfer from " + this.accountNumber, amount, recipient));
            return true;
        }
        return false;
    }

}
