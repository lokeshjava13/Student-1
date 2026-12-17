package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo12 {

	public static void main(String[] args) {
		List<String> names= new ArrayList<>();
		
		
		names.add("loki");
		names.add("akki");

		names.add("raju");

		names.add("sand");

		names.add("dev");
		
		System.out.println("Before clear :"+ names);
		System.out.println("Size :"+ names.size());
		
		names.clear();
		
		System.out.println(" Afyter clear :"+ names);
		System.out.println("Size"  + names.size());
		System.out.println("Check AFter Clear :"+names.isEmpty());
	}

}
