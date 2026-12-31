package com.orange.zencode.stream;

import java.util.List;

public class FindEvenAndOddNumbersWithList {

	public static void main(String[] args) {
		List<Integer> numbers = List.of(10, 25, 30, 15, 40, 55, 20);

		List<Integer> evenNumbers = numbers
							.stream()
							.filter(n -> n % 2 == 0)
							.toList();

		List<Integer> oddNumbers = numbers
							.stream()
							.filter(n -> n % 2 != 0)
							.toList();

		System.out.println("Even numbers: " + evenNumbers);
		System.out.println("Odd numbers: " + oddNumbers);
	}
	
}