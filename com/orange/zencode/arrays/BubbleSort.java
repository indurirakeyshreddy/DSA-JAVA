package com.orange.zencode.arrays;

import java.util.Arrays;

public class BubbleSort {

	public static void sort(int[] array) {
		boolean isSorted;

		for (int i = 0; i < array.length; i++) {
			isSorted = true;

			for (int j = 1; j < array.length - i; j++) {
				if (array[j] < array[j - 1]) {
					int temp = array[j];
					array[j] = array[j - 1];
					array[j - 1] = temp;

					isSorted = false;
				}
			}

			if (isSorted)
				return;
		}
	}

	public static void main(String[] args) {
		int[] array = { 5, 2, 4, 1, 3 };

		BubbleSort.sort(array);
		System.out.println(Arrays.toString(array));
	}

}


/*

- Best case: O(n) — already sorted array.
- Average case: O(n²).
- Worst case: O(n²).
- Space complexity: O(1).

*/