package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestHashSetDemo3 {

	public static void main(String[] args) {
		Set<String>names = new HashSet<>();
		
		names.add("loki");
		names.add("kamu");

		names.add("satish");

		names.add("santhu");
		names.add("sandu");
		
		System.out.println("Using For loop");
		
		for(String name:names) {
			System.out.println(name);
		}


		
	}

}
