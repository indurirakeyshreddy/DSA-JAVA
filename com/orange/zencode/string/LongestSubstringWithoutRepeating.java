package com.orange.zencode.string;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeating {

	public static int longestSubstring(String str) {
		if (str == null || str.isEmpty()) {
			return 0;
		}

		Map<Character, Integer> map = new HashMap<>();
		int left = 0;
		int maxLength = 0;

		for (int right = 0; right < str.length(); right++) {
			char ch = str.charAt(right);

			if (map.containsKey(ch) && map.get(ch) >= left) {
				left = map.get(ch) + 1;
			}

			map.put(ch, right);
			maxLength = Math.max(maxLength, right - left + 1);
		}

		return maxLength;
	}

	public static void main(String[] args) {
		String str = "abcbcd";
		int result = longestSubstring(str);

		System.out.println("Longest substring length: " + result);
	}

}


/*
 * Approach: Sliding Window using HashMap
 *
 * 1. Use two pointers: left and right to maintain the window.
 * 2. Store each character's latest index in the HashMap.
 * 3. If a duplicate is found within the current window,
 *    move left to the index after its previous occurrence.
 * 4. Update the character's latest index in the map.
 * 5. Calculate the current window length and update maxLength.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, k))
 * 
 * Rationale:
 * right - left + 1 → Calculates current substring length.
 * Math.max() → Keeps the highest length found so far.
 * 
 */
