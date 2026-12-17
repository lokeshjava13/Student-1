package com.collections;

import java.util.HashSet;

import java.util.Set;

public class TestHashSetDemo14 {

	public static void main(String[] args) {
		
		Set<String>names =  new HashSet<>();
        names.add("loki");
        names.add("Bhavani");
        names.add("kamu");
        names.add("devi");
        names.add("Sandu");

        names.add("loki");  //i reapeat this same name

        
        System.out.println("Hash set "+ names);
        System.out.println("Hash Size "+ names.size());

	}

}
