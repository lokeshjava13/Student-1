package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo11 {

	public static void main(String[] args) {
		List<String> names= new ArrayList<>();
		
		names.add("loki");
		names.add("akki");

		names.add("raju");

		names.add("sand");

		names.add("dev");
		
		for(String name :names) {
			System.out.println(name);
		}

		
	}

}
