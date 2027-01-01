package com.orange.zencode.stream;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstRepeatedAndNonRepeatedChar {

	public static void main(String[] args) {
		String str = "Rakesh Reddy";
		
		Map<Character, Integer> frequency = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
		}

		Character firstRepeatedChar =  frequency.entrySet().stream()
				.filter(entry -> entry.getValue() == 1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(null);

		Character firstNonRepeatedChar = frequency.entrySet().stream()
				.filter(entry -> entry.getValue() > 1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(null);
						
		System.out.println("First non-repeated character: " + firstRepeatedChar);
		System.out.println("First repeated character: " + firstNonRepeatedChar);
	}

}