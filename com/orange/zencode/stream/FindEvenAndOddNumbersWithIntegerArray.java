package com.orange.zencode.stream;

import java.util.Arrays;

public class FindEvenAndOddNumbersWithIntegerArray {

	public static void main(String[] args) {

		int[] numbers = { 10, 25, 30, 15, 40, 55, 20 };

		Integer[] evenNumbers = Arrays
					.stream(numbers)
					.filter(n -> n % 2 == 0)
					.boxed()
					.toArray(Integer[]::new);

		Integer[] oddNumbers = Arrays
					.stream(numbers)
					.filter(n -> n % 2 != 0)
					.boxed()
					.toArray(Integer[]::new);

		System.out.println("Even numbers: " + Arrays.toString(evenNumbers));
		System.out.println("Odd numbers: " + Arrays.toString(oddNumbers));

	}
}