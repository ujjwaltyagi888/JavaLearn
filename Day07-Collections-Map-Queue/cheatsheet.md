# Day 7: Collections (Map & Queue) - Cheatsheet

A one-page summary of core `Map` and `Queue` implementations and `HashMap` internals.

---

### `Map` Implementations

| Feature                | `HashMap`                               | `LinkedHashMap`                             | `TreeMap`                                      | `ConcurrentHashMap`                      |
| :--------------------- | :---------------------------------------- | :------------------------------------------ | :--------------------------------------------- | :--------------------------------------- |
| **Internal Structure** | Array of buckets (lists/trees)            | `HashMap` + Doubly-Linked List              | Red-Black Tree                                 | Segmented/sharded hash table             |
| **Performance**        | **O(1)** - Fastest                        | **O(1)** - Nearly as fast as `HashMap`      | **O(log n)** - Slower, but sorted              | High concurrency                         |
| **Ordering**           | **No order** guaranteed                   | **Insertion order** guaranteed              | **Sorted order** guaranteed                    | **No order** guaranteed                  |
| **Thread-Safety**      | **No**                                    | **No**                                      | **No**                                         | **Yes** - The standard choice for concurrent access. |
| **`null` keys?**       | Yes (one)                                 | Yes (one)                                   | No                                             | No                                       |
| **When to Use**        | Default choice for a map. Max performance, no order needed. | When you need `HashMap` speed but predictable, insertion-order iteration. | When you need the map to always be sorted by its keys. | When a map is shared and modified by multiple threads. |

---

### `HashMap` Internals - Interview Keywords

*   **`hashCode()`**: Used to calculate an initial bucket index.
*   **`equals()`**: Used to resolve collisions within a bucket.
*   **Collision**: When multiple keys map to the same bucket. Handled by storing entries in a linked list at that bucket.
*   **Initial Capacity**: The number of buckets (default: 16).
*   **Load Factor**: How full the map can get before resizing (default: 0.75).
*   **Resizing**: When `size > capacity * loadFactor`, a new, larger array is created and all entries are re-hashed into the new buckets.
*   **Treeification**: If a single bucket's linked list gets too long (default: 8), it is converted to a Red-Black Tree to improve search performance from O(n) to O(log n).

---

### `Queue` Implementations

| Feature                | `LinkedList`                              | `ArrayDeque`                                | `PriorityQueue`                                | `BlockingQueue` (Interface)                 |
| :--------------------- | :---------------------------------------- | :------------------------------------------ | :--------------------------------------------- | :------------------------------------------ |
| **Internal Structure** | Doubly-Linked List                        | Resizable Array                             | Priority Heap                                  | Varies (`ArrayBlockingQueue`, etc.)        |
| **Primary Use**        | General-purpose FIFO queue.               | **Preferred for Stacks (LIFO) and Queues (FIFO).** More efficient than `LinkedList`. | Processes elements by priority, not insertion order. | Thread-safe producer-consumer patterns.     |
| **Ordering**           | FIFO                                      | FIFO (as queue) or LIFO (as stack)          | Sorted by `Comparable` or `Comparator`.         | FIFO                                        |
| **Performance**        | O(1) for offer/poll.                      | O(1) amortized for offer/poll.              | O(log n) for offer/poll.                       | Blocking                                    |

---

### `Queue` Method Pairs (Throws Exception vs. Returns Special Value)

| Operation | Throws Exception (from `Collection`) | Returns Special Value (from `Queue`) |
| :---------- | :----------------------------------- | :------------------------------------- |
| **Insert**  | `add(e)` (throws `IllegalStateException` if full) | `offer(e)` (returns `false` if full)     |
| **Remove**  | `remove()` (throws `NoSuchElementException` if empty) | `poll()` (returns `null` if empty)     |
| **Examine** | `element()` (throws `NoSuchElementException` if empty) | `peek()` (returns `null` if empty)     |

**Best Practice**: Prefer the "Returns Special Value" methods (`offer`, `poll`, `peek`) for cleaner code that avoids `try-catch` blocks for flow control.
