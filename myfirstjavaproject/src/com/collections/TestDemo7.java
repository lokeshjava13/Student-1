package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo7 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		names.add("loki");
		names.add("gopi");	
		names.add("akki");
		names.add("sandy");
		System.out.println("Before "+names);
		
		names.remove(1);
		System.out.println("After"+ names);
		}

}
