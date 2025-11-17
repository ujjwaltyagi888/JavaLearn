# Day 6: Collections (List & Set) - Quiz

Test your understanding of Java's `List` and `Set` collections. Choose the best answer for each question.

---

**1. Which operation is fastest on an `ArrayList`?**
a) `add(0, element)`
b) `remove(0)`
c) `get(middle_index)`
d) `contains(element)`

**2. `LinkedList` is the best choice for:**
a) Frequent random access using `get(index)`.
b) Applications that need to conserve memory.
c) Implementing a LIFO stack or FIFO queue.
d) Storing primitive types directly.

**3. What happens internally when you add an element to a full `ArrayList`?**
a) It throws an `IndexOutOfBoundsException`.
b) It creates a new, larger array and copies the old elements over.
c) It links a new array to the end of the old one.
d) It automatically switches to a `LinkedList`.

**4. Modifying a collection while iterating over it with a standard `for-each` loop will likely cause:**
a) A `NullPointerException`.
b) The new element to be skipped.
c) A `ConcurrentModificationException`.
d) The loop to restart automatically.

**5. Which `Set` implementation guarantees that the iteration order will be the same as the insertion order?**
a) `HashSet`
b) `TreeSet`
c) `LinkedHashSet`
d) `SortedSet`

**6. The performance of `HashSet`'s `add`, `remove`, and `contains` methods is typically:**
a) O(n)
b) O(log n)
c) O(1)
d) O(n^2)

**7. A `TreeSet` requires that its elements either implement `Comparable` or:**
a) Have a valid `hashCode()` method.
b) A `Comparator` is provided to its constructor.
c) Are immutable.
d) Extend the `Number` class.

**8. What is the primary contract a `Set` enforces?**
a) It maintains insertion order.
b) It does not allow `null` elements.
c) It does not allow duplicate elements.
d) It keeps elements sorted.

**9. You have a `Person` object in a `HashSet`. If you change the person's name (which is used in `hashCode()`), what is the most likely outcome?**
a) The `HashSet` automatically re-hashes the element.
b) A `ConcurrentModificationException` is thrown.
c) The `HashSet` may no longer be able to find the object.
d) The `equals()` method will stop working.

**10. What does `List.subList()` return?**
a) A new `ArrayList` containing a copy of the elements.
b) A fixed-size array.
c) A view of the original list, where changes are reflected in both.
d) A `LinkedList` containing a copy of the elements.

---
### Answers

1.  **c) `get(middle_index)`**. This is an O(1) operation for `ArrayList`. The others are O(n).
2.  **c) Implementing a LIFO stack or FIFO queue**. `LinkedList` excels at adding/removing from the ends (O(1)), making it ideal for these data structures.
3.  **b) It creates a new, larger array and copies the old elements over**. This is the resize operation.
4.  **c) A `ConcurrentModificationException`**. This is thrown by fail-fast iterators when the underlying collection is modified during iteration.
5.  **c) `LinkedHashSet`**. This is its defining feature compared to `HashSet`.
6.  **c) O(1)**. This is the amortized time complexity, assuming a good hash function.
7.  **b) A `Comparator` is provided to its constructor**. This allows for custom or external sorting logic.
8.  **c) It does not allow duplicate elements**. This is the core purpose of a `Set`.
9.  **c) The `HashSet` may no longer be able to find the object**. The set looks for the object in a bucket based on its hash code. If the hash code changes, it will look in the wrong bucket.
10. **c) A view of the original list, where changes are reflected in both**. This is a common source of bugs if not handled carefully.
