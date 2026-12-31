# Arrays - Code Memory Sheet

## Two Sum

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

## Second-largest distinct value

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

## Move zeros to the end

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

## Missing number from 1 to n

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

## Maximum subarray sum - Kadane's algorithm

```java
int currentSum = arr[0];
int maxSum = arr[0];

for (int i = 1; i < arr.length; i++) {
    currentSum = Math.max(arr[i], currentSum + arr[i]);
    maxSum = Math.max(maxSum, currentSum);
}
```

## Find duplicate values

```java
Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = new HashSet<>();

for (int num : arr) {
    if (!seen.add(num)) {
        duplicates.add(num);
    }
}
```

## Bubble sort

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

## Interview Reminders

- Check edge cases: empty/short arrays, duplicate values, all-negative values, and no valid answer.
- Two Sum: check for `target - current` before storing the current number; average `O(n)` time, `O(n)` space.
- Second largest: ignore duplicates; the `Integer.MIN_VALUE` sentinel is ambiguous if it can be an input value.
- Move zeros: copying nonzeros forward preserves their order; `O(n)` time and `O(1)` extra space.
- Missing-number formula assumes values are `1..n` with exactly one missing; beware integer overflow for large `n`.
- Merge: both arrays must already be sorted; `O(n + m)` time and result space.
- Kadane: initialize from `arr[0]` so all-negative input works; array must be non-empty.
- Duplicate set: `Set.add` returns `false` for a repeated value; `duplicates` stores each repeated value once.
- Bubble sort swaps adjacent out-of-order values; early exit gives best-case `O(n)`, average/worst `O(n^2)`, `O(1)` extra space.
