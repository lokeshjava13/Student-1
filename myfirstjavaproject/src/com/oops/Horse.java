package com.oops;

public class Horse  implements Animal{
    
	@Override
	public void eat() {
				System.out.println(" horse can eat grass");
	}

	@Override
	public void sleep() {
				System.out.println("hors  can sleep lowest time");
	}

	@Override
	public void walk() {
				System.out.println("horse  like a running");
	}

	@Override
	public void sound() {
				System.out.println("Horse says neigh... neigh...");
	}

}
