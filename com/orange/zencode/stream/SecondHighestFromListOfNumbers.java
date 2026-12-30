package com.orange.zencode.stream;

import java.util.Arrays;
import java.util.List;

public class SecondHighestFromListOfNumbers {
    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 30, 50, 20, 50, 40);

        Integer secondHighest = numbers.stream()
                .distinct()
                .sorted((a, b) -> b.compareTo(a))
                .skip(1)
                .findFirst()
                .orElse(null);

        System.out.println(secondHighest);
    }
}