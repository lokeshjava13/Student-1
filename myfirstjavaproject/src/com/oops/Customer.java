package com.oops;

public class Customer {

	private String name;
	private long number;
	private String aAdhar;

	Customer(String name, long n, String  aAdhar) {
		this.name = name;
		this.number = n;
		this.aAdhar = aAdhar;

	}

	public String getName() {
		return name;
	}

	public long getNumber() {
		return number;
	}

	public String getaAdhar() {
		return aAdhar;
	}
	void displayCustomer() {

		System.out.println("name:"+getName());
		System.out.println("mobile number"+getNumber());
		System.out.println("aAdhar number" +getaAdhar());
	}

	public static void main(String[] args) {
		
	}

}
