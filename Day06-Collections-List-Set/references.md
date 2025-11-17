# Day 6: Collections (List & Set) - References

This file contains links to official documentation and high-quality articles for a deeper understanding of Java's `List` and `Set` collections.

---

### Official Oracle/Java Documentation

1.  **The Collections Framework Overview (The Java™ Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/collections/index.html](https://docs.oracle.com/javase/tutorial/collections/index.html)
    *   The main entry point for the official tutorial on the entire Collections Framework.

2.  **The `List` Interface (Java™ SE 17 API)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html)
    *   The core API documentation for the `List` interface.

3.  **The `Set` Interface (Java™ SE 17 API)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Set.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Set.html)
    *   The core API documentation for the `Set` interface.

4.  **API Docs for Implementations**:
    *   **`ArrayList`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html)
    *   **`LinkedList`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedList.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedList.html)
    *   **`HashSet`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashSet.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashSet.html)
    *   **`LinkedHashSet`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashSet.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/LinkedHashSet.html)
    *   **`TreeSet`**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeSet.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeSet.html)

---

### Seminal Books

1.  **Effective Java, 3rd Edition by Joshua Bloch**
    *   **Item 60**: `BigDecimal` for exact calculations (relevant for collections of money).
    *   **Item 63**: Beware the performance of string concatenation (relevant for creating string representations of collections).
    *   General advice on API design that applies to creating objects stored in collections.

---

### Recommended Third-Party Articles

1.  **Baeldung: `ArrayList` vs. `LinkedList`**
    *   [https://www.baeldung.com/arraylist-vs-linkedlist](https://www.baeldung.com/arraylist-vs-linkedlist)
    *   A classic comparison with performance benchmarks that clearly demonstrates the trade-offs.

2.  **Baeldung: A Guide to `HashSet`**
    *   [https://www.baeldung.com/java-hashset](https://www.baeldung.com/java-hashset)
    *   Explains the internal workings of `HashSet` and its reliance on `HashMap`.

3.  **Baeldung: A Guide to `LinkedHashSet`**
    *   [https://www.baeldung.com/java-linkedhashset](https://www.baeldung.com/java-linkedhashset)
    *   Focuses on the insertion-order guarantee and how it differs from `HashSet`.

4.  **Baeldung: A Guide to `TreeSet`**
    *   [https://www.baeldung.com/java-treeset](https://www.baeldung.com/java-treeset)
    *   Covers the sorting behavior and the need for `Comparable` or `Comparator`.

5.  **Java Code Geeks: `ConcurrentModificationException` in Java**
    *   [https://www.javacodegeeks.com/2011/05/avoid-concurrentmodificationexception.html](https://www.javacodegeeks.com/2011/05/avoid-concurrentmodificationexception.html)
    *   Explains the fail-fast mechanism and how to safely modify collections during iteration.
