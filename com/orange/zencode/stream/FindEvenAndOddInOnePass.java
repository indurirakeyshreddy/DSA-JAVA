package com.orange.zencode.stream;

import java.util.*;
import java.util.stream.Collectors;

public class FindEvenAndOddInOnePass {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 25, 30, 15, 40, 55, 20);

        Map<Boolean, List<Integer>> result = numbers
        		.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Even numbers: " + result.get(true));
        System.out.println("Odd numbers: " + result.get(false));
        
    }
    
}