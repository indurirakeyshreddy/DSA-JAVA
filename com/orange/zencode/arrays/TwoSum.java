package com.orange.zencode.arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
	public static void main(String[] args) {
		int[] arr = { -2, 7, 11, 15, 7 };
		int target = 9;

		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < arr.length; i++) {
			int complement = target - arr[i];

			if (map.containsKey(complement)) {
				System.out.println("Numbers: " + complement + ", " + arr[i]);
				System.out.println("Indexes: " + map.get(complement) + ", " + i);

				return;
			}

			map.put(arr[i], i);
		}
	}

}