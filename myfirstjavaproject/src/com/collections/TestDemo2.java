package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class TestDemo2 {

	public static void main(String[] args) {

		Queue<String> queue = new LinkedList<>();

		queue.add("Lokesh");
		queue.add("Ravi");
		queue.add("Kiran");

		System.out.println(queue);

		System.out.println(queue.poll());

		System.out.println(queue);
	}
}