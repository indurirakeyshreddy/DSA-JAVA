package com.orange.zencode.arrays;

public class KadaneAlgorithm {

	public static void main(String[] args) {
		int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

		int currentSum = arr[0];
		int maxSum = arr[0];

		for (int i = 1; i < arr.length; i++) {
			currentSum = Math.max(arr[i], currentSum + arr[i]);
			maxSum = Math.max(maxSum, currentSum);
		}

		System.out.println("Maximum subarray sum: " + maxSum);
	}

}

/*
 * 
 * Kadane’s Algorithm: Initialize currentSum and maxSum with the first element,
 * then traverse the array from left to right.
 * 
 * At each element, decide whether to start a new subarray or continue the
 * previous one by comparing the current element alone with the previous
 * currentSum plus the current element. If the current element alone is higher,
 * start a new subarray; otherwise, continue the previous subarray.
 * 
 * Choose the higher sum, update currentSum, and then update maxSum if the
 * current sum is greater.
 * 
 * Repeat until all elements are processed and return maxSum.
 * 
 */