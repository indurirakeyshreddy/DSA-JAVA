package com.orange.zencode.string;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {

	public static void main(String[] args) {
		String input = "Java is easy and Java is powerful";

		String[] words = input.split("\\s+");
		Map<String, Integer> frequency = new HashMap<>();

		for (String word : words) {
			frequency.put(word, frequency.getOrDefault(word, 0) + 1);
		}

		frequency.forEach((key, value) -> 
			System.out.println(key + " : " + value));
	}

}
