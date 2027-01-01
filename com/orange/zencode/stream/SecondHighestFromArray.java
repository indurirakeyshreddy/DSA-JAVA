package com.orange.zencode.stream;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestFromArray {
	public static void main(String[] args) {
		int[] array = { 10, 25, 5, 40, 30 };

		int secondLargest = Arrays.stream(array)
				.distinct()
				.boxed()
				.sorted(Comparator.reverseOrder())
				.skip(1).findFirst()
				.orElseThrow();

		System.out.println("Second largest: " + secondLargest);
	}
	
}