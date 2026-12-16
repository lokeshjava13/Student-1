package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo10 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		names.add("Bhumika");
		names.add("bhagya");

		names.add("lavanya");

		names.add("lalitha");

		names.add("bhavana");
		
		System.out.println("Lsit"+names);
		
		System.out.println("Check lavanya:"+names.contains("lavanya"));
		System.out.println("Check bhavana"+ names.contains("bahvana"));

	}

}
