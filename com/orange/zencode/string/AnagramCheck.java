package com.orange.zencode.string;

import java.util.HashMap;
import java.util.Map;

public class AnagramCheck {

	public static boolean areAnagram(String first, String second) {
		if (first == null || second == null) {
			return false;
		}

		first = first.replaceAll("\\s+", "").toLowerCase();
		second = second.replaceAll("\\s+", "").toLowerCase();

		if (first.length() != second.length()) {
			return false;
		}

		Map<Character, Integer> frequency = new HashMap<>();

		for (char ch : first.toCharArray()) {
			frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
		}

		for (char ch : second.toCharArray()) {
			if (!frequency.containsKey(ch)) {
				return false;
			}

			frequency.put(ch, frequency.get(ch) - 1);

			if (frequency.get(ch) == 0) {
				frequency.remove(ch);
			}
		}

		return frequency.isEmpty();
	}

	public static void main(String[] args) {
		String first = "Dormitory";
		String second = "Dirty room";

		boolean result = areAnagram(first, second);
		System.out.println("Are Anagrams: " + result);
	}

}

//===========================================================================//

//package com.orange.string;
//
//import java.util.Arrays;
//
//public class AnagramCheck {
//
//	public static void main(String[] args) {
//		var result = areAnagram("Rakesh", "Shekar");
//		System.out.println(result);
//	}
//
//	public static boolean areAnagram(String first, String second) {
//		if (first == null || second == null || first.length() != second.length()){
//			return false;
//		}
//		
//		var arr1 = first.toLowerCase().toCharArray();
//		Arrays.sort(arr1);
//		
//		var arr2 = second.toLowerCase().toCharArray();
//		Arrays.sort(arr2);
//		
//		return Arrays.equals(arr1, arr2);
//	}
//
//}
