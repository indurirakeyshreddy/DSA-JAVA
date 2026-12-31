package com.orange.zencode.stream;

import java.util.Arrays;

public class FindEvenAndOddNumbersWithIntArray {

	public static void main(String[] args) {
		int[] numbers = { 10, 25, 30, 15, 40, 55, 20 };

		int[] evenNumbers = Arrays
					.stream(numbers)
					.filter(n -> n % 2 == 0)
					.toArray();

		int[] oddNumbers = Arrays
					.stream(numbers)
					.filter(n -> n % 2 != 0)
					.toArray();

		System.out.println("Even numbers: " + evenNumbers);
		System.out.println("Odd numbers: " + oddNumbers);
	}
	
}