package com.oops;

public class SavingAccount extends Account {
    private double interestRate;

    public SavingAccount(String accountNumber, double balance, Customer customer, double interestRate) {
        super(accountNumber, balance, customer);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Interest Added: " + interest);
    }
}