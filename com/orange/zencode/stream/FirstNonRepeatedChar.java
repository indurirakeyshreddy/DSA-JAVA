package com.orange.zencode.stream;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatedChar {

	public static Character firstNonRepeatedChar(String str) {
		if (str == null || str.isEmpty()) {
			return null;
		}

		Map<Character, Integer> frequency = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			if (Character.isWhitespace(ch)) {
				continue;
			}

			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
//			frequency.merge(ch, 1, Integer::sum);
		}

		return frequency.entrySet()
					.stream()
					.filter(entry -> entry.getValue() == 1)
					.map(Map.Entry::getKey)
					.findFirst()
					.orElse(null);
	}

	public static void main(String[] args) {
		String str = "Rakesh Reddy";
		Character result = firstNonRepeatedChar(str);

		System.out.println("First non-repeated character: " + result);
	}

}