package com.collections;

import java.util.HashSet;
import java.util.Set;

public class TestHashSetDemo2 {

	public static void main(String[] args) {

		Set<String>names =  new HashSet<>();
        names.add("loki");
        names.add("Bhavani");
        names.add("kamu");
        names.add("devi");
        names.add("Sandu");
        
        System.out.println(names);
        
        names.remove("loki");
        System.out.println(names);
	}

}
