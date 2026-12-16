package com.collections;

import java.util.*;

public class TestDemoSortedList {

	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 3, 5));
		List<Integer> list2 = new ArrayList<>(Arrays.asList(2, 4, 6));

		List<Integer> merged = new ArrayList<>();
		merged.addAll(list1);
		merged.addAll(list2);

		Collections.sort(merged);

		System.out.println(merged);
	}
}