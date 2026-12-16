package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemn8 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		names.add("loki");
		names.add("gopi");

		names.add("akki");

		names.add("java");
		
		System.out.println("Before"+ names);
		System.out.println("List Size:"+names.size());

		
		names.remove(1);
		System.out.println("Afetr"+ names);
		System.out.println("List Size:"+names.size());

	}

}
