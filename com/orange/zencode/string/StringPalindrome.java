package com.orange.zencode.string;

public class StringPalindrome {
	public static void main(String[] args) {
		String input = "Madam";

		System.out.println(isPalindrome(input) ? "Palindrome" : "Not a Palindrome");
	}

	public static boolean isPalindrome(String input) {
		if (input == null) {
			return false;
		}
		
		char[] chars = input.toLowerCase().toCharArray();
		int left = 0;
		int right = input.length() - 1;

		while (left < right) {
			// Ignore non-alphanumeric characters
			while (left < right && !Character.isLetterOrDigit(chars[left])) {
				left++;
			}

			while (left < right && !Character.isLetterOrDigit(chars[right])) {
				right--;
			}

			// Compare characters
			if (chars[left] != chars[right]) {
				return false;
			}
			
			left++;
			right--;
		}
		
		return true;
	}

}