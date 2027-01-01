package com.orange.zencode.stream;

import java.util.Arrays;
import java.util.List;

public class EvenAndOddNumbersFromListToIntArray {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		int[] evenNumbers = numbers.stream()
				.filter(n -> n % 2 == 0)
				.mapToInt(Integer::intValue)
				.toArray();
				
		int[] oddNumbers = numbers.stream()
				.filter(n -> n % 2 != 0)
				.mapToInt(Integer::intValue)
				.toArray();
				
		System.out.println("Even Numbers: " + Arrays.toString(evenNumbers));
		System.out.println("Odd Numbers: " + Arrays.toString(oddNumbers));
	}

}
