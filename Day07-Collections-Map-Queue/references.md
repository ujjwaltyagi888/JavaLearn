# Day 7: Collections (Map & Queue) - References

This file contains links to official documentation and high-quality articles for a deeper understanding of Java's `Map` and `Queue` collections, especially `HashMap` internals.

---

### Official Oracle/Java Documentation

1.  **The `Map` Interface (Java™ SE 17 API)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Map.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Map.html)
    *   The core API documentation for the `Map` interface.

2.  **The `Queue` Interface (Java™ SE 17 API)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Queue.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Queue.html)
    *   The core API documentation for the `Queue` interface, detailing the two sets of methods (throws exception vs. returns special value).

3.  **API Docs for Implementations**:
    *   **`HashMap`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html)
    *   **`LinkedHashMap`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashMap.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashMap.html)
    *   **`TreeMap`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html)
    *   **`ConcurrentHashMap`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html)
    *   **`PriorityQueue`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/PriorityQueue.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/PriorityQueue.html)
    *   **`BlockingQueue`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/BlockingQueue.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/BlockingQueue.html)

---

### Seminal Books

1.  **Effective Java, 3rd Edition by Joshua Bloch**
    *   **Item 11**: Always override `hashCode` when you override `equals`. This is the most critical rule for `HashMap` and `HashSet`.
    *   **Item 81**: Prefer concurrency utilities to `wait` and `notify` (mentions `BlockingQueue`).

---

### Recommended Third-Party Articles

1.  **Baeldung: The `java.util.Map` Guide**
    *   [https://www.baeldung.com/java-map](https://www.baeldung.com/java-map)
    *   A great starting point that covers the different `Map` implementations and their characteristics.

2.  **Baeldung: A Guide to `HashMap`**
    *   [https://www.baeldung.com/java-hashmap](https://www.baeldung.com/java-hashmap)
    *   A fantastic, detailed explanation of `HashMap` internals, including load factor, resizing, and collision handling. **Highly recommended for interview preparation.**

3.  **Baeldung: A Guide to `ConcurrentHashMap`**
    *   [https://www.baeldung.com/java-concurrent-hashmap](https://www.baeldung.com/java-concurrent-hashmap)
    *   Explains how `ConcurrentHashMap` achieves thread safety and high performance.

4.  **Java Code Geeks: `HashMap` performance improvements in Java 8**
    *   [https://www.javacodegeeks.com/2014/03/hashmap-performance-improvements-in.html](https://www.javacodegeeks.com/2014/03/hashmap-performance-improvements-in.html)
    *   A good article (though a bit old) that discusses the introduction of treeification for handling hash collisions.

5.  **Baeldung: A Guide to `PriorityQueue` in Java**
    *   [https://www.baeldung.com/java-priority-queue](https://www.baeldung.com/java-priority-queue)
    *   Covers how the priority heap works and how to use it with natural ordering and custom comparators.
