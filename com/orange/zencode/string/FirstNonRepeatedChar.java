package com.orange.zencode.string;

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
			// frequency.merge(ch, 1, Integer::sum);
		}

		for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
			if (entry.getValue() == 1) {
				return entry.getKey();
			}
		}
		
		return null;
	}
	
	public static void main(String[] args) {
		String str = "Rakesh Reddy";
		Character result = firstNonRepeatedChar(str);

		System.out.println("First non-repeated character: " + result);
	}
	
}



//package com.orange.string;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class FirstNonRepeatedChar {
//
//	public char findFirstNonRepeatingChar(String str) {
//		Map<Character, Integer> map = new HashMap<>();
//
//		var chars = str.toCharArray();
//		for (var ch : chars) {
//			var count = map.containsKey(ch) ? map.get(ch) : 0;
//			map.put(ch, count + 1);
//		}
//
//		for (var ch : chars) {
//			if (map.get(ch) == 1) {
//				return ch;
//			}
//		}
//
//		return Character.MIN_VALUE;
//	}
//
//	public static void main(String[] args) {
//		FirstNonRepeatedChar solver = new FirstNonRepeatedChar();
//
//		char first = solver.findFirstNonRepeatingChar("swiss");
//		char none = solver.findFirstNonRepeatingChar("aabb");
//
//		System.out.println("First non-repeating: " + first);
//		System.out.println("None found (char code): " + (int) none);
//	}
//}