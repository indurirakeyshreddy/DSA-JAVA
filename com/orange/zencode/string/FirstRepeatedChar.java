package com.orange.zencode.string;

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

		for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
			if (entry.getValue() > 1) {
				return entry.getKey();
			}
		}

		return null;
	}

	public static void main(String[] args) {
		String str = "Rakesh Reddy";
		Character result = firstRepeatedChar(str);

		System.out.println(result);
	}
}

//package com.orange.string;
//
//import java.util.HashSet;
//import java.util.Set;
//
//public class FirstRepeatedChar {
//
//	public char findFirstRepeatedChar(String str) {
//		Set<Character> set = new HashSet<>();
//
//		for (var ch : str.toCharArray()) {
//			if (set.contains(ch))
//				return ch;
//			set.add(ch);
//		}
//
//		return Character.MIN_VALUE;
//	}
//
//	public static void main(String[] args) {
//		FirstRepeatedChar obj = new FirstRepeatedChar();
//		
//		String str = "Rakesh Reddy";
//		char result = obj.findFirstRepeatedChar(str);
//
//		System.out.println(result);
//	}
//
//}
