package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo9 {

	public static void main(String[] args) {
		List<String> names = new ArrayList<>();
		System.out.println("Check empty :"+names.isEmpty());
		
		
		names.add("loki");
		names.add("gopi");
		
		System.out.println("Check empty :"+names.isEmpty());
		System.out.print("List"+ names);
	}

}
