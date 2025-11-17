# Day 6: Collections (List & Set) - Q&A

This section contains common interview questions about Java's `List` and `Set` collections.

---

### `List` Interface

**Q1: What are the main differences between `ArrayList` and `LinkedList`?**

**A:**
*   **Internal Structure**: `ArrayList` is backed by a dynamic array, while `LinkedList` is a doubly-linked list of nodes.
*   **Performance (`get`)**: `ArrayList` provides very fast O(1) random access. `LinkedList` is slow at O(n) because it has to traverse the list.
*   **Performance (add/remove)**: `ArrayList` is slow O(n) for additions/removals at the start or middle, as it requires shifting elements. `LinkedList` is very fast O(1) for additions/removals at the ends, and O(1) in the middle *if you already have an iterator at the position*.

**Q2: When would you choose `ArrayList` over `LinkedList`?**

**A:** You should use `ArrayList` as your default `List` implementation. It's almost always the better choice, especially when the primary operations are iterating and accessing elements by index. Only consider `LinkedList` if you have a very large list and the primary operations are frequently adding or removing elements from the very beginning or end of the list.

**Q3: How does an `ArrayList` resize itself when it runs out of space?**

**A:** When you add an element to a full `ArrayList`, it performs a resize operation. It creates a new, larger array (typically 1.5 times the size of the old one), copies all the elements from the old array to the new one, and then adds the new element. This is an O(n) operation, but since it happens infrequently, the average (or "amortized") time for an `add` operation remains O(1).

**Q4: What is a "fail-fast" iterator?**

**A:** A fail-fast iterator, like the one used by `ArrayList` and `HashSet`, throws a `ConcurrentModificationException` if the collection is structurally modified (elements added or removed) from outside the iterator itself while it is being used. This is a safety mechanism to prevent unpredictable behavior from iterating over a collection that is being changed at the same time. The only safe way to modify a collection during iteration is by using the iterator's own `remove()` method.

---

### `Set` Interface

**Q5: What is the main purpose of a `Set`?**

**A:** A `Set` is a collection that guarantees it contains no duplicate elements. It is used to model the mathematical concept of a set.

**Q6: Explain the differences between `HashSet`, `LinkedHashSet`, and `TreeSet`.**

**A:**
*   **`HashSet`**: Offers the best performance (O(1) for `add`, `remove`, `contains`). It makes **no guarantees** about the iteration order. Its correctness depends on a proper `equals()` and `hashCode()` implementation.
*   **`LinkedHashSet`**: A subclass of `HashSet` that also maintains a linked list of the elements. It has nearly the same performance as `HashSet` but guarantees that the iteration order will be the **insertion order**.
*   **`TreeSet`**: Stores elements in a Red-Black Tree, which keeps them in **sorted order**. Its performance is O(log n). Elements must either implement `Comparable` or a `Comparator` must be provided to the `TreeSet`.

**Q7: What happens if you add a mutable object to a `HashSet` and then change its state?**

**A:** If you modify an object in a `HashSet` in a way that changes its `hashCode`, the `HashSet` will likely be unable to find that object again. When you call `contains()` or `remove()`, the `HashSet` will look in a different "bucket" based on the new hash code and won't find the object, even though it's still in the set. This is why it's a very bad practice to use mutable objects as elements in a `HashSet`.

**Q8: `TreeSet` uses `compareTo()` for ordering, not `equals()`. What problem can this cause?**

**A:** If the logic of your `compareTo()` method is not "consistent with equals," you can get strange behavior. For example, if your `compareTo()` method only compares on one field (e.g., `age`), the `TreeSet` might consider two different people with the same age to be the "same" element and will only store one of them, even though their `equals()` method would say they are different. The contract is: `a.compareTo(b) == 0` should return the same boolean value as `a.equals(b)`.
