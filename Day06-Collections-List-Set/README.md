# Day 6: Collections Framework Part 1 – List and Set

This section provides a deep dive into the core `List` and `Set` interfaces of the Java Collections Framework, focusing on their implementations, performance characteristics, internal workings, and common interview pitfalls.

---

### 1. `List` Interface

A `List` is an ordered collection (also known as a sequence) that can contain duplicate elements. It provides control over the position where each element is inserted and allows access to elements by their integer index.

#### a) `ArrayList`

*   **Internal Structure**: Backed by a dynamic array (`Object[]`).
*   **Performance**:
    *   **Random Access (`get(index)`): O(1)** – Extremely fast, as it's a direct array index lookup.
    *   **Add/Remove at the end (`add(E)`): O(1) amortized** – Adding to the end is fast, but if the internal array is full, it must be resized.
    *   **Add/Remove at the start or middle (`add(index, E)`, `remove(index)`): O(n)** – Slow, as it requires shifting all subsequent elements.
*   **Internal Resizing**: When an `ArrayList`'s capacity is exceeded, it creates a new, larger array (typically 1.5x the old size) and copies all elements from the old array to the new one. This is an O(n) operation, but because it happens infrequently, the cost is "amortized," making the average add time O(1).
*   **When to use**: The default choice for a `List`. Use it when you need fast random access and iteration, and when you are not frequently adding or removing elements from the beginning or middle of the list.

#### b) `LinkedList`

*   **Internal Structure**: A doubly-linked list, where each element (a "node") holds a reference to the previous and next elements in the sequence.
*   **Performance**:
    *   **Random Access (`get(index)`): O(n)** – Very slow, as it must traverse the list from the beginning or end to find the element at the specified index.
    *   **Add/Remove at the start or end (`addFirst`, `addLast`, `removeFirst`, `removeLast`): O(1)** – Extremely fast, as it only involves updating a few references.
    *   **Add/Remove in the middle**: O(n) to find the element, but O(1) to perform the actual insertion/deletion once the position is found (if you already have an iterator at that position).
*   **When to use**: Use `LinkedList` when you have a large list and will be frequently adding or removing elements from the beginning or end. It's a good choice for implementing stacks and queues.

---

### 2. `Set` Interface

A `Set` is a collection that contains no duplicate elements. It models the mathematical set abstraction.

#### a) `HashSet`

*   **Internal Structure**: Backed by a `HashMap`. The elements you add to the `HashSet` are stored as the keys of the internal `HashMap`.
*   **Performance**: **O(1) amortized** time cost for `add`, `remove`, and `contains` operations, assuming a good hash function that disperses elements properly.
*   **Ordering**: Does **not** guarantee any order. The iteration order can change over time.
*   **`equals()` and `hashCode()`**: Its performance and correctness depend entirely on the correct implementation of the `equals()` and `hashCode()` methods of the objects it stores. If two objects are equal (`.equals()` returns true), their `hashCode()` must be the same.

#### b) `LinkedHashSet`

*   **Internal Structure**: A subclass of `HashSet` that also maintains a doubly-linked list running through all of its entries.
*   **Performance**: Nearly identical to `HashSet` (O(1) for basic operations), but with slightly more overhead due to maintaining the linked list.
*   **Ordering**: Guarantees **insertion order**. When you iterate over a `LinkedHashSet`, elements will appear in the order they were inserted.
*   **When to use**: Use it when you need the uniqueness of a `Set` but also need to maintain a predictable iteration order.

#### c) `TreeSet`

*   **Internal Structure**: Backed by a Red-Black Tree (a self-balancing binary search tree).
*   **Performance**: **O(log n)** for `add`, `remove`, and `contains`. Slower than `HashSet` but still very efficient.
*   **Ordering**: Keeps elements in **sorted order**.
*   **Requirements**:
    1.  The elements must implement the `java.lang.Comparable` interface (natural ordering).
    2.  Or, you must provide a `java.util.Comparator` to the `TreeSet`'s constructor.
*   **`equals()` and `compareTo()`**: `TreeSet` uses `compareTo()` (or the `Comparator`'s `compare()` method) for all comparisons, not `equals()`. For correct behavior, it's highly recommended that the ordering be "consistent with equals" (i.e., `a.compareTo(b) == 0` should mean the same thing as `a.equals(b)`).

---

### 3. Common Interview Pitfalls

*   **Fail-Fast Iterators**: The iterators for most standard collections (like `ArrayList` and `HashSet`) are "fail-fast." If the collection is structurally modified (elements added or removed) by any means other than the iterator's own `remove()` method while the iterator is in use, it will throw a `ConcurrentModificationException`.
*   **`subList()` is a View**: `List.subList()` does not create a new list; it returns a *view* of the original list. Changes made to the sublist will be reflected in the original list, and vice versa. Structural modifications to the original list will invalidate the sublist view.
*   **Mutable Keys in `HashSet`**: If you add a mutable object to a `HashSet` and then modify the object in a way that changes its `hashCode`, the `Set` will be unable to find that object anymore. This is why it's highly recommended to use immutable objects as elements in a `Set` (or as keys in a `Map`).
