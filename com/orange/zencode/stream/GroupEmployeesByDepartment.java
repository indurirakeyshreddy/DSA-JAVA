package com.orange.zencode.stream;

import java.util.*;
import java.util.stream.Collectors;

public class GroupEmployeesByDepartment {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee("Rakesh", "IT", 80000),
            new Employee("Kiran", "IT", 90000),
            new Employee("David", "HR", 60000),
            new Employee("Rahul", "HR", 70000),
            new Employee("John", "Finance", 75000),
            new Employee("Smith", "Finance", 85000)
        );

        Map<String, List<Employee>> result =
            employees.stream()
                .collect(Collectors.groupingBy(
                    Employee::getDepartment
                ));

        result.forEach((department, employeeList) ->
            System.out.println(department + " : " + employeeList)
        );
    }
    
}