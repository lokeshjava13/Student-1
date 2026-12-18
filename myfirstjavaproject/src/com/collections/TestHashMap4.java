package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestHashMap4 {

	public static void main(String[] args) {
		Map<Integer, String> students = new HashMap<>();

		students.put(1, "loki");
		students.put(2, "raju");
		students.put(3, "santhu");
		
		System.out.println("Students old list :"+students);
		
		
		System.out.println("list of 2 is "+students.containsKey(2));
		System.out.println("list of 10 is "+students.containsKey(10));
		
		students.remove(2);
		
		System.out.println("updated list of studnets"+students);

	}

}
