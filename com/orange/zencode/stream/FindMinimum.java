package com.orange.zencode.stream;

import java.util.List;

public class FindMinimum {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 25, 30, 15, 40, 55, 20);

        Integer min = numbers.stream()
                .min(Integer::compareTo)
                .orElseThrow();

        System.out.println("Minimum number: " + min);
    }
}