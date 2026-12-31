# Streams - Code Memory Sheet

## Even and odd numbers from a `List<Integer>`

Filter into separate lists:

```java
List<Integer> evenNumbers = numbers.stream()
        .filter(n -> n % 2 == 0)
        .toList();

List<Integer> oddNumbers = numbers.stream()
        .filter(n -> n % 2 != 0)
        .toList();
```

Or split into both groups in one pass with `partitioningBy`:

```java
Map<Boolean, List<Integer>> result = numbers.stream()
        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

List<Integer> evenNumbers = result.get(true);
List<Integer> oddNumbers = result.get(false);
```

## Even and odd numbers from an `int[]`

An `int[]` stream is an `IntStream`, so collect results as primitive arrays with `toArray()`:

```java
int[] evenNumbers = Arrays.stream(numbers)
        .filter(n -> n % 2 == 0)
        .toArray();

int[] oddNumbers = Arrays.stream(numbers)
        .filter(n -> n % 2 != 0)
        .toArray();
```

To collect as `Integer[]` instead, box each `int` before creating the array:

```java
Integer[] evenNumbers = Arrays.stream(numbers)
        .filter(n -> n % 2 == 0)
        .boxed()
        .toArray(Integer[]::new);
```

For readable array output, use `Arrays.toString(evenNumbers)`; printing an array directly shows its type/hash string.

## Find duplicates

Remember: `Set.add` returns `false` if the value was already seen.

```java
Set<Integer> seen = new HashSet<>();

numbers.stream()
        .filter(n -> !seen.add(n))
        .forEach(System.out::println);
```

This prints a value for every repeated occurrence. To keep each duplicate value only once, add it to a second set:

```java
Set<Integer> duplicates = new HashSet<>();
for (int n : numbers) {
    if (!seen.add(n)) duplicates.add(n);
}
```

## Count each element

Use `groupingBy` to group equal values and `counting` to count each group.

```java
Map<Integer, Long> frequency = numbers.stream()
        .collect(Collectors.groupingBy(
                n -> n,
                Collectors.counting()
        ));
```

## First repeated / non-repeated character

Count characters with `LinkedHashMap` so the first-seen order is kept. Stream the entries to find the answer:

```java
Map<Character, Integer> frequency = new LinkedHashMap<>();
for (char ch : str.toCharArray()) {
    if (Character.isWhitespace(ch)) continue;
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
}

Character firstRepeated = frequency.entrySet().stream()
        .filter(entry -> entry.getValue() > 1)
        .map(Map.Entry::getKey)
        .findFirst()
        .orElse(null);

Character firstNonRepeated = frequency.entrySet().stream()
        .filter(entry -> entry.getValue() == 1)
        .map(Map.Entry::getKey)
        .findFirst()
        .orElse(null);
```

## Minimum and maximum in a `List<Integer>`

Use `min`/`max`; each returns an `Optional` because the list might be empty.

```java
Integer max = numbers.stream()
        .max(Integer::compareTo)
        .orElseThrow();

Integer min = numbers.stream()
        .min(Integer::compareTo)
        .orElseThrow();
```

To get both in one traversal, convert to `IntStream` and use `summaryStatistics()`:

```java
IntSummaryStatistics stats = numbers.stream()
        .mapToInt(Integer::intValue)
        .summaryStatistics();

int max = stats.getMax();
int min = stats.getMin();
```

## Second-highest distinct number

Remember: distinct -> descending sort -> skip largest -> take next.

```java
Integer secondHighest = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .orElse(null);
```

For `int[]`, call `boxed()` before sorting with `Comparator`:

```java
int secondHighest = Arrays.stream(arr)
        .distinct()
        .boxed()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .orElseThrow(() -> new RuntimeException("Second largest does not exist"));
```

## Convert a list to a map

`toMap(key, value, merge)` needs a merge rule when keys repeat. Here the later employee replaces the earlier one for that department.

```java
Map<String, Employee> byDepartment = employees.stream()
        .collect(Collectors.toMap(
                Employee::getDepartment,
                employee -> employee,
                (earlier, later) -> later
        ));
```

## Group employees by department

`groupingBy` makes each department key map to a list of employees.

```java
Map<String, List<Employee>> byDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment));
```

## Highest-paid employee in each department

Group by department, then find the maximum salary in each group.

```java
Map<String, Optional<Employee>> highestPaidByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparingDouble(Employee::getSalary)
                        )
                ));
```

## Top 3 highest-paid employees

Sort salary descending with `reversed()`, then keep the first three.

```java
List<Employee> topThree = employees.stream()
        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
        .limit(3)
        .collect(Collectors.toList());
```

## Sort a map by value

Stream the entries and sort with `Map.Entry.comparingByValue()`.

```java
map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .forEach(System.out::println);
```

## Interview reminders

- `distinct()` removes duplicates before sorting or selecting ranks.
- `skip(1).findFirst()` gets the second item after sorting; handle the case where it does not exist.
- `findFirst()` returns an `Optional`; choose `orElse(...)` or `orElseThrow()` deliberately.
- `groupingBy` groups values; `partitioningBy` splits them into `true`/`false` groups.
- Primitive arrays use primitive streams; use `boxed()` when an operation needs `Integer` values.
