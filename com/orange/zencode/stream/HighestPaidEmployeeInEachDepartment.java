package com.orange.zencode.stream;

import java.util.*;
import java.util.stream.Collectors;

public class HighestPaidEmployeeInEachDepartment {

    public static void main(String[] args) {

        List<ZEmployee> employees = Arrays.asList(
            new ZEmployee("Rakesh", "IT", 80000),
            new ZEmployee("Kiran", "IT", 90000),
            new ZEmployee("David", "HR", 60000),
            new ZEmployee("Rahul", "HR", 70000),
            new ZEmployee("John", "Finance", 75000),
            new ZEmployee("Smith", "Finance", 85000)
        );

        Map<String, Optional<ZEmployee>> result =
            employees.stream()
                .collect(Collectors.groupingBy(
                    ZEmployee::getDepartment,
                    Collectors.maxBy(
                        Comparator.comparingDouble(
                            ZEmployee::getSalary
                        )
                    )
                ));

        result.forEach((department, employee) ->
            System.out.println(department + " : " + employee.orElse(null))
        );
    }
}