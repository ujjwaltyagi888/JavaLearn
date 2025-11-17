# Day 7: Collections (Map & Queue) - Quiz

Test your understanding of Java's `Map` and `Queue` collections. Choose the best answer for each question.

---

**1. What happens when you `put` a key into a `HashMap` that already exists?**
a) It throws an `IllegalArgumentException`.
b) It adds a second entry with the same key.
c) It replaces the old value with the new value and returns the old value.
d) It does nothing.

**2. Which of these `Map` implementations guarantees iteration in sorted key order?**
a) `HashMap`
b) `LinkedHashMap`
c) `TreeMap`
d) `ConcurrentHashMap`

**3. What is the "load factor" of a `HashMap` used for?**
a) To determine the initial size of the map.
b) To calculate the hash code of a key.
c) To decide when to resize the map to a larger capacity.
d) To sort the elements in a bucket.

**4. What is the primary advantage of `ConcurrentHashMap` over `Collections.synchronizedMap(new HashMap<>())`?**
a) It maintains insertion order.
b) It allows `null` keys.
c) It provides higher concurrency through fine-grained locking.
d) It has a faster `get` operation in all cases.

**5. What will happen if you try to add a `null` key to a `TreeMap`?**
a) It will be stored successfully.
b) It will be ignored.
c) It will throw a `NullPointerException`.
d) It will throw an `IllegalArgumentException`.

**6. Which `Queue` method will throw an exception if the queue is empty?**
a) `poll()`
b) `peek()`
c) `offer()`
d) `remove()`

**7. A `PriorityQueue` orders its elements based on:**
a) Insertion order.
b) Hash code.
c) Natural ordering or a `Comparator`.
d) The order they are accessed.

**8. Which data structure is `ArrayDeque` most suitable for implementing?**
a) A `Set`
b) A `List` with frequent random access.
c) A `Stack` (LIFO).
d) A `Map`.

**9. What is "treeification" in the context of `HashMap`?**
a) The process of sorting all keys in the map.
b) The conversion of a long linked list in a bucket into a balanced tree.
c) The initial creation of the map's internal array.
d) A process used by `TreeMap` only.

**10. Which collection is best suited for implementing a producer-consumer pattern?**
a) `ArrayList`
b) `HashSet`
c) `PriorityQueue`
d) `BlockingQueue`

---
### Answers

1.  **c) It replaces the old value with the new value and returns the old value**. This is the defined behavior of `Map.put()`.
2.  **c) `TreeMap`**. This is its main feature.
3.  **c) To decide when to resize the map to a larger capacity**. When `size > capacity * loadFactor`, a resize occurs.
4.  **c) It provides higher concurrency through fine-grained locking**. This allows multiple threads to operate on the map simultaneously with less contention.
5.  **c) It will throw a `NullPointerException`**. `TreeMap` cannot compare `null` to other keys to determine its position in the sorted order.
6.  **d) `remove()`**. `poll()` returns `null`, while `remove()` throws a `NoSuchElementException`.
7.  **c) Natural ordering or a `Comparator`**. This is how it determines priority.
8.  **c) A `Stack` (LIFO)**. `ArrayDeque` is more efficient than the legacy `Stack` class for this purpose.
9.  **b) The conversion of a long linked list in a bucket into a balanced tree**. This improves performance in worst-case scenarios.
10. **d) `BlockingQueue`**. Its blocking `put()` and `take()` methods are designed specifically for this pattern.
