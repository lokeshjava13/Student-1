package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestHashMap1 {

	public static void main(String[] args) {
		Map<Integer,String> students = new HashMap<>();
		
		students.put(1, "loki");
		students.put(2, "raju");
		students.put(3, "santhu");
		
		System.out.println("Map :"+students);
		System.out.println("size :"+students.size());
	}

}
