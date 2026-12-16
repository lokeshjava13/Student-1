package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo6 {

	public static void main(String[] args) {
		
		List<String> names = new ArrayList<>();
		names.add("loki");
		names.add("gopi");
		names.add("raju");
		names.add("bhargav");
		names.add("Ashok");
		
		System.out.println("Before "+ names);
		
		names.set(1, "chandu");
		
		System.out.println("After"+names);
		
		
	}

}
  