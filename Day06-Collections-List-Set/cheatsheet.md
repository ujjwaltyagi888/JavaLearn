# Day 6: Collections (List & Set) - Cheatsheet

A one-page summary of core `List` and `Set` implementations and their trade-offs.

---

### `List` Implementations

| Feature                | `ArrayList`                               | `LinkedList`                                   |
| :--------------------- | :---------------------------------------- | :--------------------------------------------- |
| **Internal Structure** | Dynamic Array (`Object[]`)                | Doubly-Linked List (Nodes with prev/next)      |
| **`get(index)`**       | **O(1)** - Very Fast                      | **O(n)** - Very Slow                            |
| **`add(E)` (at end)**  | **O(1) amortized** - Fast                 | **O(1)** - Very Fast                            |
| **`add(index, E)`**    | **O(n)** - Slow (shifts elements)         | **O(n)** - Slow (to find position)             |
| **`remove(index)`**    | **O(n)** - Slow (shifts elements)         | **O(n)** - Slow (to find position)             |
| **`remove(0)` / `add(0, E)`** | **O(n)** - Very Slow                   | **O(1)** - Very Fast                            |
| **Memory Usage**       | More compact                              | Higher overhead (each node has extra pointers) |
| **When to Use**        | **Default choice.** Fast random access and iteration. | Frequent additions/removals at the ends. Good for Stacks/Queues. |

---

### `Set` Implementations

| Feature                | `HashSet`                                 | `LinkedHashSet`                             | `TreeSet`                                      |
| :--------------------- | :---------------------------------------- | :------------------------------------------ | :--------------------------------------------- |
| **Internal Structure** | `HashMap`                                 | `HashMap` + Doubly-Linked List              | Red-Black Tree                                 |
| **Performance**        | **O(1)** - Fastest                        | **O(1)** - Nearly as fast as `HashSet`      | **O(log n)** - Slower, but still efficient    |
| **Ordering**           | **No order** guaranteed                   | **Insertion order** guaranteed              | **Sorted order** guaranteed                    |
| **Requirements**       | `equals()` and `hashCode()` must be correct. | `equals()` and `hashCode()` must be correct. | Elements must implement `Comparable` or a `Comparator` must be provided. |
| **`null` elements?**   | Allows one `null` element.                | Allows one `null` element.                  | Does not allow `null` (by default).           |
| **When to Use**        | When you need uniqueness and max performance, and order doesn't matter. | When you need uniqueness and want to iterate in the order of insertion. | When you need uniqueness and want to keep the elements sorted at all times. |

---

### Key Concepts & Interview Traps

*   **`equals()` and `hashCode()` Contract**:
    *   If `a.equals(b)` is true, `a.hashCode()` **must** be equal to `b.hashCode()`.
    *   Crucial for `HashSet` and `LinkedHashSet` to work correctly.

*   **Mutable Keys**: **Do not use mutable objects** in a `HashSet` or `LinkedHashSet`. If you modify an object after adding it to the set in a way that changes its hash code, the set will lose track of the object.

*   **`TreeSet` and `compareTo()`**:
    *   `TreeSet` uses `compareTo()` for all comparisons, **not** `equals()`.
    *   For correct behavior, your `compareTo()` logic should be **"consistent with equals"**: `a.compareTo(b) == 0` should have the same boolean value as `a.equals(b)`.

*   **Fail-Fast Iterators**:
    *   Most collections (e.g., `ArrayList`, `HashSet`) use fail-fast iterators.
    *   If you modify the collection (add/remove) while iterating over it using a `for-each` loop, you will get a `ConcurrentModificationException`.
    *   The only safe way to modify a collection during iteration is to use the `iterator.remove()` method.

*   **`List.subList()`**:
    *   Returns a **view**, not a copy.
    *   Changes to the sublist affect the original list, and vice versa.
    *   Structural modifications to the original list will invalidate the sublist.
