package com.oops;

public class BankAccount {
	private double balance;
	

	public static void main(String[] args) {
		
		BankAccount acc = new BankAccount();
		acc.deposit(1000);
		acc.withdraw(300);
		System.out.println(acc.getBAlance());

	}

	double deposit(double amount) {
		 balance=amount+balance;
		 System.out.println("credited succesfully in" +  amount + "in your account");

		return balance;

	}
	
	double withdraw(double amount) {
		
		balance=balance -amount;
		
		System.out.println("debited innyour account "+ amount);
		return balance;
	}
	double getBAlance() {
		return balance;
	}

}
