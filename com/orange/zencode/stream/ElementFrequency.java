package com.orange.zencode.stream;

import java.util.*;
import java.util.stream.Collectors;

public class ElementFrequency {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 20, 30, 10, 20, 10, 40);

		Map<Integer, Long> frequency = numbers
			.stream()
			.collect(Collectors.groupingBy(
				n -> n, Collectors.counting()));

		System.out.println(frequency);
	}
	
}
