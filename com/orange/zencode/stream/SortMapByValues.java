package com.orange.zencode.stream;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class SortMapByValues {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<>();

		map.put(1, "Rakesh");
		map.put(2, "Kiran");
		map.put(3, "David");
		map.put(4, "Rahul");
		
		System.out.println("Ascending Order:");
		map.entrySet().stream()
			.sorted(Map.Entry.comparingByValue())
			.forEach(System.out::println);
		
		System.out.println("\nDescending order:");
		map.entrySet().stream()
			.sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
			.forEach(System.out::println);
	}
	
}
