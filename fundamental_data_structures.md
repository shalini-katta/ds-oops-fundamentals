# Fundamental Data Structures

A data structure is a way to organize, store, and access data. The following concepts apply across programming languages.

## 1. Array

An array stores elements at numbered positions called indexes. Its size is normally fixed.

Example: scores for five players.

```text
Index:  0  1  2  3  4
Value: 42 31 55 28 49
```

Operations:

```text
Read index 2       -> 55
Write index 1 = 35 -> [42, 35, 55, 28, 49]
```

Use case: storing a fixed number of related values.

## 2. Dynamic Array

A dynamic array grows automatically when more elements are added. Internally, it may create a larger array and copy values into it.

Example:

```text
Add "Ava"  -> [Ava]
Add "Ben"  -> [Ava, Ben]
Add "Cy"   -> [Ava, Ben, Cy]
```

Use case: a list whose length is not known in advance.

## 3. Linked List

A linked list is a sequence of nodes. Each node contains a value and a reference to the next node.

Example:

```text
[Ava] -> [Ben] -> [Cy] -> null
```

Operations:

```text
Insert "Zo" at the beginning -> [Zo] -> [Ava] -> [Ben] -> [Cy] -> null
Remove "Ben"                 -> [Zo] -> [Ava] -> [Cy] -> null
```

Use case: frequent insertion or removal of elements.

## 4. Doubly Linked List

Each node in a doubly linked list points to both the next node and the previous node.

```text
null <- [Ava] <-> [Ben] <-> [Cy] -> null
```

Use case: navigation in both directions, such as browser history pages or a music playlist.

## 5. Stack

A stack follows **Last-In, First-Out (LIFO)**. Data is added and removed from the top.

Example:

```text
Push 10  -> [10]
Push 20  -> [10, 20]
Push 30  -> [10, 20, 30]
Pop      -> 30
```

Use cases:

- Undo operations.
- Function call history.
- Reversing a sequence.

## 6. Queue

A queue follows **First-In, First-Out (FIFO)**. The oldest item leaves first.

Example:

```text
Enqueue Ava -> [Ava]
Enqueue Ben -> [Ava, Ben]
Enqueue Cy  -> [Ava, Ben, Cy]
Dequeue     -> Ava
```

Use cases:

- Waiting lines.
- Printer jobs.
- Processing tasks in arrival order.

## 7. Deque

A deque is a double-ended queue. Elements can be added or removed from either end.

Example:

```text
Add at front "Ava" -> [Ava]
Add at back  "Ben" -> [Ava, Ben]
Remove front       -> Ava
Remove back        -> Ben
```

Use case: algorithms that need access to both ends.

## 8. Priority Queue

A priority queue always provides the item with the highest or lowest priority before the others.

Example:

```text
Tasks:
(A, priority 3)
(B, priority 1)
(C, priority 2)

Remove highest priority -> B
Next                    -> C
Next                    -> A
```

Use case: emergency-room scheduling or task prioritization.

## 9. Hash Table

A hash table stores key-value pairs and finds values using a calculated position from the key.

Example:

```text
Key    -> Value
"Ava"  -> 20
"Ben"  -> 22
"Cy"   -> 19

Lookup "Ben" -> 22
Lookup "Cy"  -> 19
```

Use case: fast lookup, such as finding a student's record from an ID.

## 10. Set

A set is a collection that does not contain duplicate values.

Example:

```text
Add red   -> {red}
Add blue  -> {red, blue}
Add red   -> {red, blue}

Contains blue? -> true
```

Use cases:

- Tracking unique visitors.
- Checking whether a value exists.
- Set operations such as union and intersection.

## 11. Tree

A tree consists of nodes connected by parent-child relationships. It usually starts with one root node.

Example:

```text
        10
       /  \\
      5    15
     / \\
    2   7
```

Use case: representing a hierarchy or organizing searchable values.

## 12. Binary Search Tree

A binary search tree is a binary tree with an ordering rule:

- Smaller values belong in the left subtree.
- Larger values belong in the right subtree.

Example:

```text
        10
       /  \\
      5    15
     / \\     \\
    2   7    20
```

Search for `7`:

```text
10 -> 7 is smaller, go left
5  -> 7 is larger, go right
7  -> found
```

Use case: fast insertion, removal, and searching when the tree remains balanced.

## 13. Heap

A heap is a tree-based structure that keeps the highest or lowest value at the root.

Example of a minimum heap:

```text
      10
     /  \\
    20  30
   / \\
  40 50
```

The smallest value is at the root.

Use case: priority queues and repeatedly finding the minimum or maximum.

## 14. Graph

A graph is a set of nodes connected by edges. A node is called a vertex, and a connection is called an edge.

Example:

```text
A -- B
|    |
C -- D
```

Connections:

```text
A: B, C
B: A, D
C: A, D
D: B, C
```

Use cases:

- Social networks.
- Maps and routes.
- Connections between computers.

Graphs may be:

- **Directed:** edges have a direction, such as `A -> B`.
- **Undirected:** edges work both ways, such as `A -- B`.
- **Weighted:** edges have costs, such as distance or price.

## 15. Trie

A trie is a tree used to store strings by their characters.

Example for `cat`, `can`, and `car`:

```text
root
  |
  c
  |
  a
 /|\\
 t n r
```

Use case: word lookup, autocomplete, and dictionary operations.

## Quick comparison

| Data structure | Main feature | Common operations | Typical use |
|---|---|---|---|
| Array | Fixed numbered positions | Read, write | Indexed data |
| Dynamic array | Automatically grows | Add, remove, access | General list |
| Linked list | Nodes connected by references | Insert, remove | Frequent changes |
| Doubly linked list | Links in both directions | Traverse both ways | Bidirectional navigation |
| Stack | LIFO | Push, pop | Undo and recursion |
| Queue | FIFO | Enqueue, dequeue | Waiting lists |
| Deque | Operations on both ends | Add/remove first or last | Flexible ordering |
| Priority queue | Highest or lowest priority first | Insert, remove priority item | Scheduling |
| Hash table | Key-based lookup | Insert, find, remove | Fast lookup |
| Set | Unique values | Add, remove, contains | Tracking uniqueness |
| Tree | Hierarchical nodes | Insert, remove, search | Hierarchies |
| Binary search tree | Ordered binary nodes | Search, insert, remove | Sorted searching |
| Heap | Minimum or maximum at root | Insert, remove root | Priority operations |
| Graph | Vertices and edges | Traverse, find paths | Networks and routes |
| Trie | Characters form paths | Insert, search prefix | Text searching |

## Common time complexity

The values below describe common or average cases. Exact performance depends on implementation and data.

| Data structure | Search | Insert | Delete |
|---|---|---:|---:|
| Array | $O(n)$ | $O(n)$ | $O(n)$ |
| Dynamic array | $O(n)$ | $O(1)$ at the end, $O(n)$ otherwise | $O(n)$ |
| Linked list | $O(n)$ | $O(1)$ when node is known | $O(1)$ when node is known |
| Hash table | $O(1)$ average | $O(1)$ average | $O(1)$ average |
| Binary search tree | $O(\log n)$ average | $O(\log n)$ average | $O(\log n)$ average |
| Balanced tree | $O(\log n)$ | $O(\log n)$ | $O(\log n)$ |
| Heap | $O(n)$ | $O(\log n)$ | $O(\log n)$ |
