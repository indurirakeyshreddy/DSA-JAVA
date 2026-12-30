package com.orange.zencode.stream;

import java.util.List;

public class FindOddNumbers {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 25, 30, 15, 40, 55, 20);

        List<Integer> oddNumbers = numbers.stream()
                .filter(n -> n % 2 != 0)
                .toList();

        System.out.println("Odd numbers: " + oddNumbers);
    }
}