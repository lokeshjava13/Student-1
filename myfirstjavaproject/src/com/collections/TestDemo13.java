package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemo13 {

	public static void main(String[] args) {

		List<String> students = new ArrayList<>();

		students.add("loki");
		students.add("akki");

		students.add("raju");

		students.add("sand");

		students.add("dev");

		List<String> heroes = new ArrayList<>();
		heroes.add("prabhas");
		heroes.add("Ntr");

		heroes.add("ALLU Arjun");

		heroes.add("Gangotri");

		heroes.add("Kiran Abbavaram");
		
		
		System.out.println("Students: "+students);
		System.out.println("heroes  : "+heroes);

         students.addAll(heroes);
         System.out.println("Students and heroes :"+students);
		
		
	}

}
