package com.pluralsight.finance;

import java.math.BigDecimal;

public class BankAccount implements Valuable {
    private int accountNumber;
    private String name;
    private BigDecimal balance;

    public BankAccount(int accountNumber, BigDecimal balance, String name) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.name = name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;

    }
    public void deposit(double amount) {
        balance = balance.add(BigDecimal.valueOf(amount));

    } public void withdraw(double amount) {
        balance = balance.subtract(BigDecimal.valueOf(amount));
    }

    @Override
    public double getValue() {
        return balance.doubleValue();
    }
}
