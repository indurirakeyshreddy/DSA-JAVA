package com.orange.zencode.string;

public class CountVowels {
	public static int countVowels(String str) {
		if (str == null) {
			return 0;
		}

		int count = 0;
		String vowels = "aeiou";

		for (char ch : str.toLowerCase().toCharArray()) {
			if (vowels.indexOf(ch) != -1) {
				count++;
			}
		}

		return count;
	}

	public static void main(String[] args) {
		String str = "Hello World";
		int result = countVowels(str);
		
		System.out.println("Vowel count: " + result);
	}
	
}