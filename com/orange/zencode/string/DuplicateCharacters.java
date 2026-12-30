package com.orange.zencode.string;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacters {

	public static void main(String[] args) {
		String input = "Rakesh Reddy";
		
		Map<Character, Integer> frequency = new HashMap<>();
		
		for (char ch : input.toCharArray()) {
			if (Character.isWhitespace(ch)) {
				continue;
			}
			
			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
//			frequency.merge(ch, 1, Integer::sum);
		}
		
		frequency.forEach((ch, count) -> {
			if (count > 1) {
				System.out.println(ch + " = " + count);
			}
		});
	}
	
}