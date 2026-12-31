package com.orange.zencode.stream;

import java.util.*;
import java.util.stream.Collectors;

public class Top3HighestPaidEmployees {

    public static void main(String[] args) {

        List<ZEmployee> employees = Arrays.asList(
            new ZEmployee("Rakesh", "IT", 80000),
            new ZEmployee("Kiran", "IT", 90000),
            new ZEmployee("David", "HR", 60000),
            new ZEmployee("Rahul", "HR", 70000),
            new ZEmployee("John", "Finance", 75000),
            new ZEmployee("Smith", "Finance", 85000)
        );

        List<ZEmployee> result = employees.stream()
                .sorted(Comparator.comparingDouble(
                        ZEmployee::getSalary
                ).reversed())
                .limit(3)
                .collect(Collectors.toList());

        result.forEach(System.out::println);
    }
    
}
