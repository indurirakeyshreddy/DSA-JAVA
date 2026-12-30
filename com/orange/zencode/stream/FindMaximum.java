package com.orange.zencode.stream;

import java.util.List;

public class FindMaximum {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 25, 30, 15, 40, 55, 20);

        Integer max = numbers.stream()
                .max(Integer::compareTo)
                .orElseThrow();

        System.out.println("Maximum number: " + max);
    }
}