package com.orange.zencode.stream;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstRepeatedChar {

	public static Character firstRepeatedChar(String str) {
		if (str == null || str.isEmpty()) {
			return null;
		}

		Map<Character, Integer> frequency = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			if (Character.isWhitespace(ch)) {
				continue;
			}

			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
		}

		return frequency.entrySet()
				.stream()
				.filter(entry -> entry.getValue() > 1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(null);
	}

	public static void main(String[] args) {
		String str = "apple";
		Character result = firstRepeatedChar(str);

		System.out.println(result);
	}
}