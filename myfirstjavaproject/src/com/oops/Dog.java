package com.oops;

public class Dog implements Animal {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();
		d.sleep();
		d.sound();
		d.walk();
	}

	@Override
	public void eat() {
		System.out.println(" dog is Eating curd rice");
	}

	@Override
	public void sleep() {
		System.out.println("sleep only morning ");
	}

	@Override
	public void walk() {
		System.out.println("walk on 4 legs");
	}

	@Override
	public void sound() {
		System.out.println("bow -bow");
	}

}
