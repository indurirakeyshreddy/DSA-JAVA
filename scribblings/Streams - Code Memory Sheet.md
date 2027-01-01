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

To collect the filtered values as an `int[]`:

```java
int[] evenNumbers = numbers.stream()
        .filter(n -> n % 2 == 0)
        .mapToInt(Integer::intValue)
        .toArray();

int[] oddNumbers = numbers.stream()
        .filter(n -> n % 2 != 0)
        .mapToInt(Integer::intValue)
        .toArray();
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
                n -> n, Collectors.counting()));
```

## First repeated / non-repeated element

```java
Map<Integer, Long> frequency = numbers.stream()
        .collect(Collectors.groupingBy(
                n -> n, Collectors.counting()));

Integer firstRepeated = frequency.entrySet().stream()
        .filter(entry -> entry.getValue() > 1)
        .map(Map.Entry::getKey)
        .findFirst()
        .orElse(-1);

Integer firstNonRepeated = frequency.entrySet().stream()
        .filter(entry -> entry.getValue() == 1)
        .map(Map.Entry::getKey)
        .findFirst()
        .orElse(-1);
```

## First repeated / non-repeated character

```java
Map<Character, Integer> frequency = new LinkedHashMap<>();

for (char ch : str.toCharArray()) {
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

To find both in one pass:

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
        .orElseThrow();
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
System.out.println("Ascending Order:");
map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .forEach(System.out::println);

System.out.println("\nDescending order:");
map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
        .forEach(System.out::println);
```

To preserve the sorted entry order in a new map:

```java
Map<Integer, String> ascendingMap = map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue())
        .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (earlier, later) -> earlier,
                LinkedHashMap::new));

Map<Integer, String> descendingMap = map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
        .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (earlier, later) -> earlier,
                LinkedHashMap::new));
```

## Interview Reminders

- `filter` keeps matching elements; `toList()` collects them.
- `partitioningBy` splits values into `true`/`false` groups; `groupingBy` groups by a key.
- `Set.add(value)` returns `false` for an already-seen value. To print duplicate values only once, add `.distinct()`.
- `LinkedHashMap` preserves insertion order; this lets the character stream find the first match.
- Use `mapToInt(Integer::intValue).toArray()` to collect a filtered `List<Integer>` directly into an `int[]`.
- `groupingBy(n -> n, counting())` can find the first repeated or non-repeated element through frequency filters.
- `min`, `max`, and `findFirst` return `Optional`; decide how to handle an empty result.
- Use `distinct().sorted(descending).skip(1).findFirst()` for the second-highest distinct value.
- `toMap` needs a merge function when keys may repeat; `(earlier, later) -> later` keeps the later value.
- Use `Comparator.reverseOrder()` with `Map.Entry.comparingByValue()` for descending value order.
- Use `Collectors.toMap(..., LinkedHashMap::new)` to preserve sorted entry order in a new map.
- For `int[]`, `Arrays.stream` creates an `IntStream`; use `boxed()` for object operations, and `Arrays.toString(array)` to print arrays.
- `summaryStatistics()` gets min and max together in one traversal.
