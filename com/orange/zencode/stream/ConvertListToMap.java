package com.orange.zencode.stream;
// Convert a List into a Map and handle duplicate keys.

import java.util.*;
import java.util.stream.Collectors;

public class ConvertListToMap {

	public static void main(String[] args) {

		List<ZEmployee> employees = Arrays.asList(
				new ZEmployee("Rakesh", "IT", 80000),
				new ZEmployee("Kiran", "IT", 90000),
				new ZEmployee("David", "HR", 60000),
				new ZEmployee("Rahul", "HR", 70000),
				new ZEmployee("John", "Finance", 75000)
		);

		Map<String, ZEmployee> result = employees.stream()
				.collect(
					Collectors.toMap(
						ZEmployee::getDepartment,
						e -> e,
						(e1, e2) -> e2
					)
				);

		result.forEach((department, employee) -> 
				System.out.println(department + " : " + employee)
				);
	}
}