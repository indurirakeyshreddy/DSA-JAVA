# Streams - Code Memory Sheet

## Even and odd numbers from a `List<Integer>`

```java
List<Integer> evenNumbers = numbers.stream()
        .filter(n -> n % 2 == 0)
        .toList();

List<Integer> oddNumbers = numbers.stream()
        .filter(n -> n % 2 != 0)
        .toList();
```

To find both in one pass:

```java
Map<Boolean, List<Integer>> result = numbers.stream()
        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

List<Integer> evenNumbers = result.get(true);
List<Integer> oddNumbers = result.get(false);
```

## Even and odd numbers from an `int[]`

```java
int[] evenNumbers = Arrays.stream(numbers)
        .filter(n -> n % 2 == 0)
        .toArray();

int[] oddNumbers = Arrays.stream(numbers)
        .filter(n -> n % 2 != 0)
        .toArray();
```

To collect the filtered values as an `Integer[]`:

```java
Integer[] evenNumbers = Arrays.stream(numbers)
        .filter(n -> n % 2 == 0)
        .boxed()
        .toArray(Integer[]::new);
```

## Find duplicates

```java
Set<Integer> seen = new HashSet<>();

numbers.stream()
        .filter(n -> !seen.add(n))
        .distinct()
        .forEach(System.out::println);
```

## Count each element

```java
Map<Integer, Long> frequency = numbers.stream()
        .collect(Collectors.groupingBy(
                n -> n,
                Collectors.counting()
        ));
```

## First repeated / non-repeated character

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

```java
Integer max = numbers.stream()
        .max(Integer::compareTo)
        .orElseThrow();

Integer min = numbers.stream()
        .min(Integer::compareTo)
        .orElseThrow();
```

```java
IntSummaryStatistics stats = numbers.stream()
        .mapToInt(Integer::intValue)
        .summaryStatistics();

int max = stats.getMax();
int min = stats.getMin();
```

## Second-highest distinct number

```java
Integer secondHighest = numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .orElse(null);
```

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

```java
Map<String, Employee> byDepartment = employees.stream()
        .collect(Collectors.toMap(
                Employee::getDepartment,
                employee -> employee,
                (earlier, later) -> later
        ));
```

## Group employees by department

```java
Map<String, List<Employee>> byDepartment = employees.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment));
```

## Highest-paid employee in each department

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

```java
List<Employee> topThree = employees.stream()
        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
        .limit(3)
        .collect(Collectors.toList());
```

## Sort a map by value

```java
map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .forEach(System.out::println);
```

## Interview Reminders

- `filter` keeps matching elements; `toList()` collects them.
- `partitioningBy` splits values into `true`/`false` groups; `groupingBy` groups by a key.
- `Set.add(value)` returns `false` for an already-seen value. To print duplicate values only once, add `.distinct()`.
- `LinkedHashMap` preserves insertion order; this lets the character stream find the first match. The examples skip whitespace.
- `min`, `max`, and `findFirst` return `Optional`; decide how to handle an empty result.
- Use `distinct().sorted(descending).skip(1).findFirst()` for the second-highest distinct value.
- `toMap` needs a merge function when keys may repeat; `(earlier, later) -> later` keeps the later value.
- For `int[]`, `Arrays.stream` creates an `IntStream`; use `boxed()` for object operations, and `Arrays.toString(array)` to print arrays.
- `summaryStatistics()` gets min and max together in one traversal.
