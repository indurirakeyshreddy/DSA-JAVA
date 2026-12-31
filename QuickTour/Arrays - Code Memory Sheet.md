# Arrays - Code Memory Sheet

Quick recall: identify whether the problem needs a scan, two pointers, a lookup set/map, or a running sum.

## Two Sum

Remember: for each number, look for `target - current` among earlier numbers.

```java
Map<Integer, Integer> indexes = new HashMap<>();

for (int i = 0; i < arr.length; i++) {
    int complement = target - arr[i];
    if (indexes.containsKey(complement)) {
        System.out.println(indexes.get(complement) + ", " + i);
        return;
    }
    indexes.put(arr[i], i);
}
```

Time: `O(n)` average; space: `O(n)`. Store only after checking so an element is not paired with itself.

## Second-largest distinct value

Remember: when a new largest appears, push the old largest down to second place.

```java
int largest = Integer.MIN_VALUE;
int secondLargest = Integer.MIN_VALUE;

for (int num : arr) {
    if (num > largest) {
        secondLargest = largest;
        largest = num;
    } else if (num > secondLargest && num != largest) {
        secondLargest = num;
    }
}
```

This follows the folder's `Integer.MIN_VALUE` sentinel approach; if that value can occur in input, use a separate `foundSecond` flag instead of treating the sentinel as "not found."

## Move zeros to the end

Remember: copy nonzeros forward, then fill the rest with zeroes. This keeps nonzero order.

```java
int index = 0;
for (int i = 0; i < arr.length; i++) {
    if (arr[i] != 0) {
        arr[index] = arr[i];
        index++;
    }
}
while (index < arr.length) {
    arr[index] = 0;
    index++;
}
```

Time: `O(n)`; extra space: `O(1)`.

## Missing number from 1 to n

Assumption: values are from `1` through `n`, with exactly one missing.

```java
int n = arr.length + 1;
int expectedSum = n * (n + 1) / 2;
int actualSum = 0;

for (int num : arr) {
    actualSum += num;
}
int missing = expectedSum - actualSum;
```

## Merge two sorted arrays

Remember: compare the current elements, append the smaller, then copy whichever array remains.

```java
int[] result = new int[arr1.length + arr2.length];
int i = 0, j = 0, k = 0;

while (i < arr1.length && j < arr2.length) {
    if (arr1[i] <= arr2[j]) {
        result[k++] = arr1[i++];
    } else {
        result[k++] = arr2[j++];
    }
}
while (i < arr1.length) result[k++] = arr1[i++];
while (j < arr2.length) result[k++] = arr2[j++];
```

Time: `O(n + m)`; result space: `O(n + m)`.

## Maximum subarray sum - Kadane's algorithm

Remember: at each value, either start fresh or extend the current subarray.

```java
int currentSum = arr[0];
int maxSum = arr[0];

for (int i = 1; i < arr.length; i++) {
    currentSum = Math.max(arr[i], currentSum + arr[i]);
    maxSum = Math.max(maxSum, currentSum);
}
```

Initialize from `arr[0]` so all-negative arrays work. Time: `O(n)`; extra space: `O(1)`.

## Find duplicate values

Remember: `Set.add` is `false` when the number was already present.

```java
Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = new HashSet<>();

for (int num : arr) {
    if (!seen.add(num)) {
        duplicates.add(num);
    }
}
```

`duplicates` contains each repeated value once. Time: `O(n)` average; space: `O(n)`.

## Bubble sort

Remember: compare neighbors and swap out-of-order values; after each pass, the largest remaining value is at the end.

```java
for (int i = 0; i < array.length; i++) {
    boolean isSorted = true;
    for (int j = 1; j < array.length - i; j++) {
        if (array[j] < array[j - 1]) {
            int temp = array[j];
            array[j] = array[j - 1];
            array[j - 1] = temp;
            isSorted = false;
        }
    }
    if (isSorted) return;
}
```

Best case: `O(n)` with the early exit; average/worst: `O(n^2)`; extra space: `O(1)`.

## Interview reminders

- Check edge cases: empty/short arrays, duplicate values, all-negative values, and no valid answer.
- State assumptions clearly, especially the expected range for the missing-number formula.
- For two-pointer merge, both input arrays must already be sorted.
