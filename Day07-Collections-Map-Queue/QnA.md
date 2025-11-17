# Day 7: Collections (Map & Queue) - Q&A

This section contains common interview questions about Java's `Map` and `Queue` collections, with a strong focus on `HashMap` internals.

---

### `Map` Interface & `HashMap`

**Q1: Can you explain how `HashMap` works internally?**

**A:** `HashMap` uses an array of "buckets" to store key-value pairs. When you `put(key, value)`:
1.  The `key`'s `hashCode()` is calculated.
2.  This hash is used to determine an index (a bucket) in the internal array.
3.  If the bucket is empty, the new entry is stored there.
4.  If the bucket is not empty (a **hash collision**), the new entry is added to a linked list at that bucket. `equals()` is used to check if the key already exists in the list.
5.  If the linked list in a bucket gets too long (8 or more elements), it is converted into a balanced Red-Black Tree to improve search performance from O(n) to O(log n).

**Q2: What is a hash collision and how does `HashMap` handle it?**

**A:** A hash collision occurs when two different keys produce the same hash code, or their hash codes map to the same array index. `HashMap` handles this by storing multiple entries in the same bucket using a linked list. When retrieving a value, it first finds the bucket by hash code, then iterates through the linked list, using the `equals()` method to find the correct key.

**Q3: What are the "load factor" and "initial capacity" of a `HashMap`?**

**A:**
*   **Initial Capacity**: The number of buckets in the hash table when it is first created. The default is 16.
*   **Load Factor**: A measure of how full the hash table is allowed to get before its capacity is automatically increased. The default is 0.75. When the number of entries exceeds `capacity * load factor`, the map is resized.

**Q4: Why is `HashMap` not thread-safe? What can happen if you use it in a multi-threaded environment?**

**A:** `HashMap` is not synchronized. If multiple threads modify it concurrently (e.g., one thread calls `put()` while another is also calling `put()` or iterating), it can lead to an inconsistent internal state. The most notorious issue is that a concurrent resize operation can cause an infinite loop during a subsequent `get()` operation. For thread-safe operations, you must use `ConcurrentHashMap` or manually synchronize access.

**Q5: What are the main differences between `HashMap`, `LinkedHashMap`, and `TreeMap`?**

**A:**
*   **`HashMap`**: Offers the best performance (O(1)), but makes no guarantees about iteration order.
*   **`LinkedHashMap`**: Almost as fast as `HashMap`, but it maintains **insertion order**.
*   **`TreeMap`**: Slower (O(log n)), but it keeps the keys in **sorted order**.

**Q6: Can a `HashMap` have a `null` key? What about a `TreeMap`?**

**A:**
*   **`HashMap`**: Yes, it allows exactly one `null` key and multiple `null` values.
*   **`TreeMap`**: No, it does not allow `null` keys because it needs to compare keys to maintain sorted order, and `null` cannot be compared. It will throw a `NullPointerException`.

**Q7: What is `ConcurrentHashMap` and why is it better than `Collections.synchronizedMap(new HashMap<>())`?**

**A:** `ConcurrentHashMap` is a thread-safe implementation of `Map` designed for high concurrency. It is much better than a synchronized `HashMap` because it uses fine-grained locking (locking only specific parts of the map, or "segments") instead of locking the entire map for every modification. This allows multiple threads to read and write to different parts of the map simultaneously, resulting in significantly higher throughput.

---

### `Queue` Interface

**Q8: What is the difference between a `Queue`'s `offer()` and `add()` methods?**

**A:**
*   **`add()`**: Comes from the `Collection` interface. It will throw an `IllegalStateException` if the element cannot be added (e.g., if the queue is full).
*   **`offer()`**: Comes from the `Queue` interface. It is designed for bounded (fixed-size) queues. It will return `false` if the element cannot be added, but it won't throw an exception.

Similarly, `remove()` throws an exception if the queue is empty, while `poll()` returns `null`. `element()` throws an exception, while `peek()` returns `null`.

**Q9: What is a `PriorityQueue`?**

**A:** A `PriorityQueue` is a queue that orders its elements according to their natural ordering or a supplied `Comparator`. The head of the queue is always the element with the highest priority (the "least" element according to the sort order). It is implemented as a priority heap.

**Q10: What is a `BlockingQueue` and what is it used for?**

**A:** A `BlockingQueue` is a queue that provides blocking operations. If you try to take an element from an empty queue, the `take()` method will block until an element becomes available. If you try to put an element into a full queue, the `put()` method will block until space becomes available. This makes `BlockingQueue`s extremely useful for implementing the **producer-consumer pattern**, where they act as a thread-safe channel for communication between threads.
