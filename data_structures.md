# Java Data Structures

A data structure organizes elements so a program can store, find, update, and remove them efficiently. These examples use Java's standard collection classes.

## 1. Array

An array stores elements in a fixed-size, indexed sequence.

```java
int[] numbers = {10, 20, 30};
System.out.println(numbers[0]); // 10
System.out.println(numbers.length); // 3
```

- Access by index: fast.
- Size: fixed after creation.
- Best for: values with a known, fixed size.

## 2. ArrayList

`ArrayList` stores an ordered list that can grow or shrink.

```java
import java.util.ArrayList;

ArrayList<String> names = new ArrayList<>();
names.add("Ava");
names.add("Ben");
System.out.println(names.get(0)); // Ava
names.remove("Ben");
```

- Access by index: fast.
- Inserting or removing near the beginning: slower because later elements move.
- Best for: frequent reading and appending.

## 3. LinkedList

`LinkedList` stores elements as a sequence of connected nodes.

```java
import java.util.LinkedList;

LinkedList<String> names = new LinkedList<>();
names.addFirst("Ava");
names.addLast("Ben");
System.out.println(names.removeFirst()); // Ava
```

- Adding or removing at the ends: fast.
- Access by index: slower than `ArrayList`.
- Best for: frequent insertions and removals.

## 4. Stack

A stack follows **Last-In, First-Out (LIFO)**. The last item added is the first one removed.

```java
import java.util.Deque;
import java.util.ArrayDeque;

Deque<String> stack = new ArrayDeque<>();
stack.push("First");
stack.push("Second");
System.out.println(stack.pop()); // Second
```

- Add: `push()`.
- Remove: `pop()`.
- Best for: undo actions, browser history, and expression processing.

## 5. Queue

A queue follows **First-In, First-Out (FIFO)**. The first item added is the first one removed.

```java
import java.util.Queue;
import java.util.LinkedList;

Queue<String> queue = new LinkedList<>();
queue.offer("Ava");
queue.offer("Ben");
System.out.println(queue.poll()); // Ava
```

- Add: `offer()`.
- Remove: `poll()`.
- Best for: task scheduling and print queues.

## 6. Deque

A deque (double-ended queue) allows elements to be added or removed from both ends.

```java
import java.util.ArrayDeque;
import java.util.Deque;

Deque<String> deque = new ArrayDeque<>();
deque.addFirst("Ava");
deque.addLast("Ben");
System.out.println(deque.removeLast()); // Ben
```

- Can behave as a stack or queue.
- Best for: situations needing access at both ends.

## 7. PriorityQueue

A priority queue removes elements by priority instead of insertion order. Integers use their natural ascending order.

```java
import java.util.PriorityQueue;

PriorityQueue<Integer> tasks = new PriorityQueue<>();
tasks.offer(30);
tasks.offer(10);
tasks.offer(20);
System.out.println(tasks.poll()); // 10
```

- The smallest value is removed first by default.
- Best for: scheduling work by importance or urgency.

## 8. HashSet

A `HashSet` stores unique values without a guaranteed iteration order.

```java
import java.util.HashSet;

HashSet<String> visited = new HashSet<>();
visited.add("London");
visited.add("London");
visited.add("Paris");
System.out.println(visited.size()); // 2
```

- Duplicate values are ignored.
- Best for: membership checks and unique values.

## 9. LinkedHashSet

A `LinkedHashSet` stores unique values while preserving insertion order.

```java
import java.util.LinkedHashSet;

LinkedHashSet<String> names = new LinkedHashSet<>();
names.add("Ava");
names.add("Ben");
names.add("Ava");
System.out.println(names); // [Ava, Ben]
```

- Unique values.
- Preserves insertion order.
- Best for: ordered lists that must not contain duplicates.

## 10. TreeSet

A `TreeSet` stores unique values in sorted order.

```java
import java.util.TreeSet;

TreeSet<Integer> scores = new TreeSet<>();
scores.add(50);
scores.add(20);
scores.add(30);
System.out.println(scores); // [20, 30, 50]
```

- Values are automatically sorted.
- Duplicate values are ignored.
- Best for: sorted unique values.

## 11. HashMap

A `HashMap` stores key-value pairs. Keys must be unique.

```java
import java.util.HashMap;

HashMap<String, Integer> ages = new HashMap<>();
ages.put("Ava", 20);
ages.put("Ben", 22);
System.out.println(ages.get("Ava")); // 20
```

- Fast lookup by key.
- Does not guarantee iteration order.
- Best for: lookups such as ID to name or word to count.

## 12. LinkedHashMap

A `LinkedHashMap` stores key-value pairs while preserving insertion order.

```java
import java.util.LinkedHashMap;

LinkedHashMap<String, Integer> ages = new LinkedHashMap<>();
ages.put("Ava", 20);
ages.put("Ben", 22);
System.out.println(ages); // {Ava=20, Ben=22}
```

- Unique keys.
- Preserves insertion order.
- Best for: ordered maps or predictable iteration.

## 13. TreeMap

A `TreeMap` stores key-value pairs with keys in sorted order.

```java
import java.util.TreeMap;

TreeMap<String, Integer> ages = new TreeMap<>();
ages.put("Ben", 22);
ages.put("Ava", 20);
System.out.println(ages); // {Ava=20, Ben=22}
```

- Keys are sorted.
- Keys must be unique.
- Best for: sorted map operations.

## Quick comparison

| Structure | Ordering | Duplicates allowed? | Main use |
|---|---|---|---|
| Array | Index order | Yes | Fixed-size indexed data |
| ArrayList | Insertion order | Yes | General ordered list |
| LinkedList | Insertion order | Yes | Fast end insertions/removals |
| Stack | LIFO | Yes | Most-recent item first |
| Queue | FIFO | Yes | Oldest item first |
| Deque | Both ends | Yes | Operations at either end |
| PriorityQueue | Priority order | Yes | Highest-priority item first |
| HashSet | Usually not guaranteed | No | Unique values |
| LinkedHashSet | Insertion order | No | Ordered unique values |
| TreeSet | Sorted order | No | Sorted unique values |
| HashMap | Usually not guaranteed | Keys: no | Fast key lookup |
| LinkedHashMap | Insertion order | Keys: no | Ordered key lookup |
| TreeMap | Sorted key order | Keys: no | Sorted key lookup |

## Time complexity: common operations

The values below are typical averages or general cases.

| Structure | Add | Remove | Access/find |
|---|---|---|---|
| Array | $O(n)$ | $O(n)$ | $O(1)$ |
| ArrayList | $O(1)$ at end | $O(n)$ | $O(1)$ |
| LinkedList | $O(1)$ at ends | $O(1)$ at ends | $O(n)$ |
| Stack | $O(1)$ | $O(1)$ | $O(1)$ for top |
| Queue | $O(1)$ | $O(1)$ | $O(1)$ for front |
| HashSet | $O(1)$ | $O(1)$ | $O(1)$ |
| HashMap | $O(1)$ | $O(1)$ | $O(1)$ by key |
| TreeSet | $O(\log n)$ | $O(\log n)$ | $O(\log n)$ |
| TreeMap | $O(\log n)$ | $O(\log n)$ | $O(\log n)$ |
