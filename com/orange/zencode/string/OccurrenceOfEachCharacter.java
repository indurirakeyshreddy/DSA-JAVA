package com.orange.zencode.string;

import java.util.HashMap;
import java.util.Map;

public class OccurrenceOfEachCharacter {
	public static void main(String[] args) {
		countCharacters("Rakesh Reddy");
	}

	public static void countCharacters(String str) {
		if (str == null || str.isEmpty()) {
			return;
		}

		Map<Character, Integer> frequency = new HashMap<>();
		for (char ch : str.toCharArray()) {
			if (Character.isWhitespace(ch)) {
				continue;
			}
			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}
	}

}
