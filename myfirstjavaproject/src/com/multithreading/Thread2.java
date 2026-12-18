package com.multithreading;

class MyRunnable implements Runnable {
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println("Runnable Thread: " + i);
		}
	}
}

public class Thread2 {
	public static void main(String[] args) {
		MyRunnable r = new MyRunnable();
		Thread t1 = new Thread(r); 
		t1.start();

		for (int i = 1; i <= 5; i++) {
			System.out.println("Main Thread: " + i);
		}
	}
}