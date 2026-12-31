# String - Code Memory Sheet

## ReverseString

```java
String input = "bus";
char[] chars = input.toCharArray();
int left = 0, right = chars.length - 1;
while (left < right) {
    char temp = chars[left];
    chars[left] = chars[right];
    chars[right] = temp;
    left++; right--;
}
System.out.println(new String(chars));
```

## StringPalindrome

```java
char[] chars = input.toLowerCase().toCharArray();
int left = 0, right = input.length() - 1;
while (left < right) {
    if (chars[left] != chars[right]) return false;
    left++; right--;
}
return true;
```

## AnagramCheck

```java
first = first.replaceAll("\\s+", "").toLowerCase();
second = second.replaceAll("\\s+", "").toLowerCase();
if (first.length() != second.length()) return false;
Map<Character, Integer> frequency = new HashMap<>();
for (char ch : first.toCharArray())
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
for (char ch : second.toCharArray()) {
    if (!frequency.containsKey(ch)) return false;
    frequency.put(ch, frequency.get(ch) - 1);
    if (frequency.get(ch) == 0) frequency.remove(ch);
}
return frequency.isEmpty();
```

## LongestSubstringWithoutRepeating

```java
Map<Character, Integer> map = new HashMap<>();
int left = 0, maxLength = 0;
for (int right = 0; right < str.length(); right++) {
    char ch = str.charAt(right);
    if (map.containsKey(ch) && map.get(ch) >= left)
        left = map.get(ch) + 1;
    map.put(ch, right);
    maxLength = Math.max(maxLength, right - left + 1);
}
return maxLength;
```

Remember: duplicate -> left = previous index + 1.

## LongestCommonPrefix

```java
for (int i = 0; i < strs[0].length(); i++) {
    char ch = strs[0].charAt(i);
    for (int j = 1; j < strs.length; j++) {
        if (i >= strs[j].length() || strs[j].charAt(i) != ch)
            return strs[0].substring(0, i);
    }
}
return strs[0];
```

## FirstRepeatedChar

```java
Map<Character, Integer> frequency = new LinkedHashMap<>();
for (char ch : str.toCharArray()) {
    if (Character.isWhitespace(ch)) continue;
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
}
for (Map.Entry<Character, Integer> entry : frequency.entrySet())
    if (entry.getValue() > 1) return entry.getKey();
return null;
```

## FirstNonRepeatedChar

```java
Map<Character, Integer> frequency = new LinkedHashMap<>();
for (char ch : str.toCharArray()) {
    if (Character.isWhitespace(ch)) continue;
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
}
for (Map.Entry<Character, Integer> entry : frequency.entrySet())
    if (entry.getValue() == 1) return entry.getKey();
return null;
```

## DuplicateCharacters

```java
Map<Character, Integer> frequency = new HashMap<>();
for (char ch : input.toCharArray()) {
    if (Character.isWhitespace(ch)) continue;
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
}
frequency.forEach((ch, count) -> {
    if (count > 1) System.out.println(ch + " = " + count);
});
```

## OccurrenceOfEachCharacter

```java
Map<Character, Integer> frequency = new HashMap<>();
for (char ch : str.toCharArray()) {
    if (Character.isWhitespace(ch)) continue;
    frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
}
for (Map.Entry<Character, Integer> entry : frequency.entrySet())
    System.out.println(entry.getKey() + " = " + entry.getValue());
```

## CountVowels

```java
String vowels = "aeiou";
int count = 0;
for (char ch : str.toLowerCase().toCharArray())
    if (vowels.indexOf(ch) != -1) count++;
return count;
```

## WordFrequency

```java
String[] words = input.split("\\s+");
Map<String, Integer> frequency = new HashMap<>();
for (String word : words)
    frequency.put(word, frequency.getOrDefault(word, 0) + 1);
frequency.forEach((key, value) ->
    System.out.println(key + " : " + value));
```
