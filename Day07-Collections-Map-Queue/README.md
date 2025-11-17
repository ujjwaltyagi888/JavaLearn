# Day 7: Collections Framework Part 2 – Map and Queue

This section covers the `Map` and `Queue` interfaces, with a deep dive into `HashMap` internals, other `Map` implementations, and common `Queue` types.

---

### 1. `Map` Interface

A `Map` is an object that maps keys to values. A map cannot contain duplicate keys; each key can map to at most one value.

#### a) `HashMap`

*   **Internal Structure**: An array of nodes (often called buckets). Each node can be a linked list of entries or, if it becomes too long, a balanced tree (Red-Black Tree).
*   **Performance**: **O(1) amortized** for `put` and `get`, assuming a good hash function. In the worst case (many hash collisions), performance degrades to O(n) for linked lists or O(log n) for trees.
*   **Ordering**: Makes **no guarantees** about the order of the map.
*   **How it works**:
    1.  When you `put(key, value)`, `HashMap` calculates the `key.hashCode()`.
    2.  It uses this hash to compute an index in the internal array (a "bucket").
    3.  If the bucket is empty, a new entry node is placed there.
    4.  If the bucket is not empty (a **hash collision**), the new entry is added to the linked list at that bucket. If the list grows too long (by default, 8 elements), it is converted into a Red-Black Tree to improve performance from O(n) to O(log n).
*   **`null` keys/values**: Allows one `null` key and multiple `null` values.
*   **Not Thread-Safe**: If a `HashMap` is modified by multiple threads concurrently without external synchronization, it can lead to an inconsistent state and infinite loops during resizing.

#### b) `LinkedHashMap`

*   **Internal Structure**: Extends `HashMap` and also maintains a doubly-linked list running through all its entries.
*   **Performance**: Nearly identical to `HashMap`, with a slight overhead for maintaining the linked list.
*   **Ordering**: Guarantees **insertion order** (or, optionally, access order).
*   **When to use**: When you need the performance of a `HashMap` but also need to maintain a predictable iteration order.

#### c) `TreeMap`

*   **Internal Structure**: A Red-Black Tree.
*   **Performance**: **O(log n)** for `put`, `get`, `remove`, and `containsKey`.
*   **Ordering**: Keeps entries sorted according to the **natural ordering** of its keys, or by a `Comparator` provided at map creation time.
*   **Requirements**: Keys must implement `Comparable` or a `Comparator` must be supplied.
*   **`null` keys**: Does not allow `null` keys (as it cannot compare `null`).

#### d) `ConcurrentHashMap`

*   **Internal Structure**: A highly optimized hash table designed for concurrent access. In modern Java, it uses fine-grained locking on different segments of the map, allowing multiple threads to read and write concurrently with minimal contention.
*   **Performance**: Provides high concurrency for retrievals and allows for a configurable level of concurrency for updates.
*   **Thread-Safety**: It is the go-to, thread-safe implementation of `Map`.
*   **When to use**: Any time a `Map` needs to be shared and modified by multiple threads. It offers far better performance than a synchronized `HashMap` (`Collections.synchronizedMap(new HashMap<>())`).

---

### 2. `Queue` Interface

A `Queue` is a collection used to hold elements prior to processing. Besides basic `Collection` operations, queues provide additional insertion, extraction, and inspection operations. Queues typically, but do not necessarily, order elements in a FIFO (first-in, first-out) manner.

#### a) `LinkedList`

*   `LinkedList` implements the `Queue` interface, making it a common choice for a simple, non-blocking FIFO queue.
*   `add()`/`offer()`: Adds an element to the end.
*   `remove()`/`poll()`: Removes an element from the front.
*   `element()`/`peek()`: Looks at the element at the front without removing it.

#### b) `PriorityQueue`

*   **Internal Structure**: A priority heap.
*   **Ordering**: Elements are ordered according to their **natural ordering** or by a `Comparator`. The "head" of the queue is the *least* element with respect to the specified ordering.
*   **Performance**: **O(log n)** for `add` and `poll` operations.
*   **When to use**: When you need to process elements based on their priority, not just their insertion order.

#### c) `Deque` (Double-Ended Queue)

*   An interface that extends `Queue`. It supports element insertion and removal at both ends.
*   `ArrayDeque` is the recommended implementation for a general-purpose stack or queue, as it is more efficient than `LinkedList`.

#### d) `BlockingQueue`

*   An interface that extends `Queue` and provides blocking operations for when the queue is empty (on retrieval) or full (on insertion).
*   **Use Case**: Essential for implementing the **producer-consumer pattern**, where one or more threads are producing items and others are consuming them from a shared queue.
*   **Implementations**: `ArrayBlockingQueue` (fixed-size, array-backed), `LinkedBlockingQueue` (optionally bounded, node-backed).

---

### 3. Key `HashMap` Concepts for Interviews

*   **Load Factor**: A measure of how full the hash table is allowed to get before its capacity is automatically increased. The default is 0.75. A lower load factor reduces collisions but uses more memory.
*   **Initial Capacity**: The initial number of buckets in the hash table. The default is 16. Setting this correctly can prevent costly resizing operations if you know how many elements you will store.
*   **Treeification**: The process of converting a linked list in a bucket to a Red-Black Tree when it becomes too long (threshold is 8). This improves worst-case performance from O(n) to O(log n).
