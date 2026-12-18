package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestHashSetDemo4 {

	public static void main(String[] args) {
		Set<String> set1 = new HashSet<>();

		set1.add("loki");
		set1.add("adhi");

		set1.add("raju");

		set1.add("santhu");

		set1.add("mani");

		Set<String> set2 = new HashSet<>();

		set2.add("jhony");
		set2.add("idly");

		set2.add("boss");

		set2.add("vinay");

		set2.add("dp");
		
		set1.addAll(set2);
		
		System.out.println("using add all:"+set1);
		
		set1.clear();
		System.out.println("After clear :"+set1);
		System.out.println("Check empty :"+set1.isEmpty());
		

	}

}
