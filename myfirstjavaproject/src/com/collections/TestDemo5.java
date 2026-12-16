package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo5 {

	public static void main(String[] args) {

		List<String> names = new ArrayList<>();
		
		names.add("loki");
		names.add("gopi");
		names.add("raji");
		names.add("bhagi");
		names.add("jaggi");
		
		System.out.println(names.get(2));
	}

}
