package com.orange.zencode.stream;

import java.util.List;
import java.util.IntSummaryStatistics;

public class FindMaxAndMinInOnePass {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 25, 30, 15, 40, 55, 20);

        IntSummaryStatistics stats = numbers.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        System.out.println("Maximum: " + stats.getMax());
        System.out.println("Minimum: " + stats.getMin());
    }
    
}