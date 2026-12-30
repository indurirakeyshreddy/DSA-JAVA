package com.orange.zencode.string;

public class LongestCommonPrefix {

	public static void main(String[] args) {
		String[] strs = { "flower", "flow", "flight" };
		String result = longestCommonPrefix(strs);

		System.out.println("Longest Common Prefix: " + result);
	}

	public static String longestCommonPrefix(String[] strs) {
		if (strs == null || strs.length == 0) {
			return "";
		}

		for (int i = 0; i < strs[0].length(); i++) {
			char ch = strs[0].charAt(i);

			for (int j = 1; j < strs.length; j++) {
				if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
					return strs[0].substring(0, i);
				}
			}
		}

		return strs[0];
	}
}

/*
 * Approach: Vertical Scanning
 *
 * 1. Take the first string as the reference string. 
 * 2. Iterate through each character of the reference string. 
 * 3. Compare the current character with the same position in all remaining strings. 
 * 4. If a mismatch or shorter string is found, return the common prefix identified so far. 
 * 5. If all characters match, return the first string.
 *
 * Time Complexity: O(n * m) 
 * Space Complexity: O(1) auxiliary space
 *
 * Rationale: 
 * charAt(i) -> Gets the character at the current index. 
 * substring(0, i) -> Returns the common prefix up to index i.
 * 
 * n = Number of strings 
 * m = Length of the shortest string
 *
 */
