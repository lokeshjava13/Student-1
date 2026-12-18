package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestHashMap3 {

	public static void main(String[] args) {
		Map<Integer, String> students = new HashMap<>();

		students.put(1, "loki");
		students.put(2, "raju");
		students.put(3, "santhu");
		
		System.out.println("Students old list :"+students);
		
		students.put(2,"Durga prasad");
		System.out.println("updated list of students :"+students);
		

	}

}
