package com.orange.zencode.stream;
// Convert a List into a Map and handle duplicate keys.

import java.util.*;
import java.util.stream.Collectors;

public class ConvertListToMap {

	public static void main(String[] args) {

		List<Employee> employees = Arrays.asList(
				new Employee("Rakesh", "IT", 80000),
				new Employee("Kiran", "IT", 90000),
				new Employee("David", "HR", 60000),
				new Employee("Rahul", "HR", 70000),
				new Employee("John", "Finance", 75000)
		);

		Map<String, Employee> result = employees.stream()
				.collect(
					Collectors.toMap(
						Employee::getDepartment,
						e -> e,
						(e1, e2) -> e2
					)
				);

		result.forEach((department, employee) -> 
				System.out.println(department + " : " + employee)
				);
	}
}