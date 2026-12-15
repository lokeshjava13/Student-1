package com.collections;

import java.util.HashMap;

public class TestDemo3 {

	public static void main(String[] args) {

		HashMap<Integer, String> students = new HashMap<>();

		students.put(101, "Lokesh");
		students.put(102, "Ravi");
		students.put(103, "Kiran");

		System.out.println(students);

		System.out.println(students.get(101));
	}
}