# Day 7: Collections (Map & Queue) - Exercises

These exercises will provide hands-on practice with `Map` and `Queue` implementations, focusing on `HashMap` internals and common use cases.

---

### Exercise 1: `HashMap` vs. `LinkedHashMap` vs. `TreeMap`

**Task**: Compare the ordering behavior of the three main `Map` implementations.

1.  Create a `HashMap`, a `LinkedHashMap`, and a `TreeMap`.
2.  Insert the following key-value pairs into **each** map in this specific order: `(4, "David")`, `(1, "Alice")`, `(3, "Charlie")`, `(2, "Bob")`.
3.  Iterate over the entry set of each map and print the keys and values.
4.  Observe and explain the output order for each map:
    *   `HashMap`: No guaranteed order.
    *   `LinkedHashMap`: Insertion order (`4`, `1`, `3`, `2`).
    *   `TreeMap`: Natural (key) sorted order (`1`, `2`, `3`, `4`).

**Goal**: Clearly see the difference in ordering guarantees between the three `Map` types.

---

### Exercise 2: `HashMap` and Custom Objects

**Task**: Use a custom object as a key in a `HashMap` and demonstrate the importance of `equals()` and `hashCode()`.

1.  Create a `Book` class with `isbn` (String) and `title` (String) fields.
2.  **Crucially**, implement `equals()` and `hashCode()` based **only** on the `isbn` field.
3.  In `main`, create a `HashMap<Book, String>` where the value is the book's location in a library (e.g., "Shelf A-1").
4.  Create a `Book` instance and `put` it into the map.
5.  Create a *new* `Book` instance with the **same ISBN** but a different title.
6.  Use this new `Book` object to `get` the location from the map. It should successfully retrieve the value.
7.  Explain why this works.

**Goal**: Reinforce that `HashMap` relies entirely on the `equals()` and `hashCode()` implementation of its keys.

---

### Exercise 3: `PriorityQueue`

**Task**: Use a `PriorityQueue` to process tasks based on priority.

1.  Create a `Task` class that implements `Comparable<Task>`. It should have a `priority` (int, where 1 is highest) and a `description` (String).
2.  Implement the `compareTo()` method to sort tasks by their priority.
3.  In `main`, create a `PriorityQueue<Task>`.
4.  Add several `Task` objects to the queue with different priorities and in a random order.
5.  Use a `while` loop with `queue.poll()` to remove and print each task from the queue.
6.  Observe that the tasks are processed in priority order, not insertion order.

**Goal**: Understand how a `PriorityQueue` uses an object's natural ordering to determine which element to process next.

---

### Exercise 4: Using `ArrayDeque` as a Stack

**Task**: Implement a simple stack (LIFO - Last-In, First-Out) using `ArrayDeque`.

1.  In `main`, create an `ArrayDeque<String>`.
2.  Use the `push()` method to add several elements to the deque (e.g., "A", "B", "C").
3.  Use the `peek()` method to look at the top element without removing it.
4.  Use a `while` loop with `pop()` to remove and print each element from the deque until it is empty.
5.  Observe that the elements are printed in reverse order of insertion ("C", "B", "A").

**Goal**: Learn that `ArrayDeque` is the modern, preferred implementation for a stack over the legacy `Stack` class.

---

### Exercise 5: Word Frequency Counter

**Task**: A classic interview problem. Use a `HashMap` to count the frequency of words in a given text.

1.  Start with a sample `String` of text (e.g., "the quick brown fox jumps over the lazy dog").
2.  Split the string into an array of words.
3.  Create a `HashMap<String, Integer>`.
4.  Iterate through the array of words. For each word:
    *   If the word is already a key in the map, increment its value.
    *   If not, add the word to the map with a value of 1.
    *   (Hint: `map.getOrDefault(word, 0) + 1` is a clean way to do this).
5.  Print the final map to show the frequency of each word.

**Goal**: Solve a practical problem using the core functionality of a `HashMap`.
