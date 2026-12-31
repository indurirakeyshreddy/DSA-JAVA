# Stream - Code Memory Sheet

Quick recall: `source.stream() -> intermediate operations -> terminal operation`.
`filter` keeps items, `map` transforms items, and `collect` builds a result.

## Even and odd numbers

```java
List<Integer> evenNumbers = numbers.stream()
        .filter(n -> n % 2 == 0)
        .toList();

List<Integer> oddNumbers = numbers.stream()
        .filter(n -> n % 2 != 0)
        .toList();
```

To collect both groups in one pass:

```java
Map<Boolean, List<Integer>> result = numbers.stream()
        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

List<Integer> evens = result.get(true);
List<Integer> odds = result.get(false);
```

## Find duplicates

Remember: `Set.add` returns `false` if the item was already seen.

```java
Set<Integer> seen = new HashSet<>();

numbers.stream()
        .filter(n -> !seen.add(n))
        .forEach(System.out::println);
```

## Count each element

Use `groupingBy` to make groups and `counting` to count each group.

```java
Map<Integer, Long> frequency = numbers.stream()
        .collect(Collectors.groupingBy(
                n -> n,
                Collectors.counting()
        ));
```

## First repeated / non-repeated character

Count with `LinkedHashMap` to preserve the characters' insertion order, then stream its entries.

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

## Minimum and maximum

`min`/`max` return an `Optional` because the stream could be empty.

```java
Integer min = numbers.stream()
        .min(Integer::compareTo)
        .orElseThrow();

Integer max = numbers.stream()
        .max(Integer::compareTo)
        .orElseThrow();
```

For both at once:

```java
IntSummaryStatistics stats = numbers.stream()
        .mapToInt(Integer::intValue)
        .summaryStatistics();

int min = stats.getMin();
int max = stats.getMax();
```

## Second-highest distinct number

Remember the order: remove duplicates, sort descending, skip the largest, take next.

```java
Integer secondHighest = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .orElse(null);
```

For `int[]`, box primitive ints before using `Comparator`:

```java
int secondHighest = Arrays.stream(arr)
        .distinct()
        .boxed()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .orElseThrow();
```

## Convert a list to a map

`toMap(key, value, merge)` needs a merge rule if keys can repeat.
Here the later employee replaces the earlier one for the same department.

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

Sort salary descending with `reversed()`, then `limit(3)`.

```java
List<Employee> topThree = employees.stream()
        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
        .limit(3)
        .collect(Collectors.toList());
```

## Sort a map by value

Stream the entries, sort with `Map.Entry.comparingByValue()`.

```java
map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .forEach(System.out::println);
```

## Interview reminders

- `distinct()` removes duplicates before sorting or selecting ranks.
- `skip(1).findFirst()` gets the second item after sorting.
- `findFirst()` returns an `Optional`; choose `orElse(...)` or `orElseThrow()` deliberately.
- `groupingBy` groups items; `partitioningBy` splits them into `true`/`false` groups.
- For primitive `int` streams, use `boxed()` when the next operation needs `Integer` objects.
