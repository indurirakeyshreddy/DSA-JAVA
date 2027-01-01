package com.orange.zencode.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstRepeatedAndNonRepeatedElements {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 1, 2, 3);

		Map<Integer, Long> frequencyMap = numbers.stream()
				.collect(Collectors.groupingBy(n -> n, Collectors.counting()));

		int firstRepeatedElement = frequencyMap.entrySet().stream()
				.filter(entry -> entry.getValue() > 1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(-1);
				
		int firstNonRepeatedElement = frequencyMap.entrySet().stream()
				.filter(entry -> entry.getValue() == 1)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse(-1);
		
		System.out.println("First repeated element: " + firstRepeatedElement);
		System.out.println("First non-repeated element: " + firstNonRepeatedElement);
	}

}
