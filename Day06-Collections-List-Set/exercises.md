# Day 6: Collections (List & Set) - Exercises

These exercises will provide hands-on practice with `List` and `Set` implementations and their common pitfalls.

---

### Exercise 1: `ArrayList` vs. `LinkedList` Performance

**Task**: Write a small benchmark to compare the performance of adding elements to the beginning of an `ArrayList` vs. a `LinkedList`.

1.  Create two methods:
    *   `void addToBeginning(List<Integer> list, int numElements)`: This method should add `numElements` to the *beginning* of the given list (i.e., at index 0).
2.  In your `main` method:
    *   Create an `ArrayList` and a `LinkedList`.
    *   Use `System.nanoTime()` to measure how long `addToBeginning` takes for each list with a large number of elements (e.g., 100,000).
    *   Print the results and explain why `LinkedList` is significantly faster for this specific operation.

**Goal**: Physically see the O(n) vs. O(1) performance difference for adding to the front of a list.

---

### Exercise 2: The `equals()` and `hashCode()` Contract with `HashSet`

**Task**: Demonstrate what happens when a mutable object in a `HashSet` is modified.

1.  Create a simple `MutablePerson` class with a `name` field and a setter for the name.
2.  Implement `equals()` and `hashCode()` based on the `name` field.
3.  In `main`:
    *   Create a `HashSet<MutablePerson>`.
    *   Create an instance of `MutablePerson` (e.g., with name "Alice") and add it to the set.
    *   Verify that `set.contains(alice)` returns `true`.
    *   Now, call `alice.setName("Bob")` to modify the object *after* it has been added to the set.
    *   Verify that `set.contains(alice)` now returns `false`.
4.  Explain why the `HashSet` can no longer find the object.

**Goal**: Understand why using mutable objects as keys in hash-based collections is dangerous.

---

### Exercise 3: `HashSet` vs. `LinkedHashSet` vs. `TreeSet`

**Task**: Compare the ordering behavior of the three main `Set` implementations.

1.  Create a `HashSet`, a `LinkedHashSet`, and a `TreeSet` of `String`.
2.  Add the following strings to **each** set in this specific order: "Charlie", "Alice", "Eve", "Bob".
3.  Iterate over each set and print its elements.
4.  Observe and explain the output order for each set:
    *   `HashSet`: No guaranteed order.
    *   `LinkedHashSet`: Insertion order ("Charlie", "Alice", "Eve", "Bob").
    *   `TreeSet`: Natural (alphabetical) sorted order ("Alice", "Bob", "Charlie", "Eve").

**Goal**: Clearly see the difference in ordering guarantees between the three `Set` types.

---

### Exercise 4: `TreeSet` with a Custom `Comparator`

**Task**: Use a `TreeSet` to store objects with a custom sorting logic.

1.  Create a `Book` class with `title` (String) and `publicationYear` (int) fields.
2.  Do **not** make `Book` implement `Comparable`.
3.  In `main`, create a `TreeSet<Book>`. When you try to add a `Book` object, it will fail with a `ClassCastException`.
4.  Fix this by providing a `Comparator` to the `TreeSet`'s constructor that sorts `Book` objects by their `publicationYear`.
    ```java
    Comparator<Book> yearComparator = Comparator.comparingInt(Book::getPublicationYear);
    Set<Book> books = new TreeSet<>(yearComparator);
    ```
5.  Add several `Book` objects with different publication years and print the set to verify they are sorted correctly.

**Goal**: Learn how to use a `Comparator` to provide custom sorting logic for collections like `TreeSet`.

---

### Exercise 5: Fail-Fast Iterator

**Task**: Intentionally cause a `ConcurrentModificationException`.

1.  Create an `ArrayList` of strings.
2.  Use a `for-each` loop to iterate over the list.
3.  Inside the loop, try to add or remove an element directly from the list (e.g., `myList.remove(someElement)`).
4.  Run the code and observe the `ConcurrentModificationException`.
5.  **Bonus**: Refactor the code to safely remove an element during iteration using an `Iterator` and its `remove()` method.

**Goal**: Understand the fail-fast mechanism and the correct way to modify a collection while iterating.
