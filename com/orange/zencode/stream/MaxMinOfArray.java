package com.orange.zencode.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxMinOfArray {

    public static void main(String[] args) {
    
        List<Integer> numbers = 
        		Arrays.asList(10, 25, 5, 40, 15, 2, 50);
        
        // Find Maximum
        Optional<Integer> max = numbers.stream()
                .max(Integer::compareTo);
                
        // Find Minimum
        Optional<Integer> min = numbers.stream()
                .min(Integer::compareTo);
                
        System.out.println(max.orElse(null));
        System.out.println(min.orElse(null));
    }
}

