package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestHashSetDemo16 {

	public static void main(String[] args) {
		Set<String> names = new HashSet<>();
		names.add("loki");
		names.add("Bhavani");
		names.add("kamu");
		names.add("devi");
		names.add("Sandu");
		
		names.size();
		System.out.println("SIze  :"+names.size());
		System.out.println("IS Empty "+names.isEmpty());
		System.out.println("is it contain loki :"+ names.contains("loki"));
	}

}
