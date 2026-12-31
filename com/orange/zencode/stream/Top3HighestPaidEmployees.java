package com.orange.zencode.stream;

import java.util.*;
import java.util.stream.Collectors;

public class Top3HighestPaidEmployees {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Rakesh", "IT", 80000),
            new Employee("Kiran", "IT", 90000),
            new Employee("David", "HR", 60000),
            new Employee("Rahul", "HR", 70000),
            new Employee("John", "Finance", 75000),
            new Employee("Smith", "Finance", 85000)
        );

        List<Employee> result = employees.stream()
                .sorted(Comparator.comparingDouble(
                        Employee::getSalary
                ).reversed())
                .limit(3)
                .collect(Collectors.toList());

        result.forEach(System.out::println);
    }
    
}
