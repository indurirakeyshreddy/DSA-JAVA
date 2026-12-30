package com.orange.zencode.stream;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestFromArrayOfNumbers {
	public static void main(String[] args) {
		int[] arr = { 10, 25, 5, 40, 30 };

		int secondLargest = Arrays
				.stream(arr)
				.distinct()
				.boxed()
				.sorted(Comparator.reverseOrder())
				.skip(1).findFirst()
				.orElseThrow(() -> new RuntimeException("Second largest does not exist"));

		System.out.println("Second largest: " + secondLargest);
	}
	
}