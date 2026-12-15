package com.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TestCollDemo1 {

	public static void main(String[] args) {

		System.out.println("--- LIST: Reel Scenes ---");
		List<String> scenes = new ArrayList<>();
		scenes.add("1. Amma + Nanna");
		scenes.add("2. Bike Scene");
		scenes.add("3. Cheppu Scene");
		scenes.add("4. Kastapade Scene");
		scenes.add("5. Last Scene");
		scenes.add("3. Cheppu Scene");

		for (String s : scenes) {
			System.out.println(s);
		}

		System.out.println("\n--- SET: Bike Friends ---");
		Set<String> friends = new HashSet<>();
		friends.add("Raju");
		friends.add("Kiran");
		friends.add("Raju");
		System.out.println(friends);

		System.out.println("\n--- MAP: Scene Number ---");
		Map<Integer, String> reelMap = new HashMap<>();
		reelMap.put(1, "Amma + Nanna");
		reelMap.put(2, "Bike Scene");
		reelMap.put(3, "Cheppu Scene");

		System.out.println("Scene 2 enti? " + reelMap.get(2));
	}
}