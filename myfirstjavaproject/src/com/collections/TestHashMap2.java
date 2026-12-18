package com.collections;

import java.util.HashMap;
import java.util.Map;

public class TestHashMap2 {

	public static void main(String[] args) {
		Map<Integer,String> students = new HashMap<>();
		
		
		students.put(1, "loki");
		students.put(2, "raju");
		students.put(3, "santhu");
		
		System.out.println(" no 1  name :"+ students.get(1));
		System.out.println(" no 3  name :"+ students.get(3));
		System.out.println(" no 4  name :"+ students.get(4));
		
	}

}
