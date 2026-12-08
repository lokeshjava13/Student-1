package com.oops;

public class BankMain {
    public static void main(String[] args) {
        Customer c1 = new Customer("Rahul", 9876543210L, "1234-5678-9012");
        SavingAccount acc = new SavingAccount("ACC101", 10000, c1, 5);

        acc.displayAccount();
        acc.deposit(2000);
        acc.withdraw(500);
        acc.addInterest();
        acc.displayAccount();
    }
}