# Day 2: Data Types, Strings, and Wrappers - Exercises

These exercises will help you solidify your understanding of primitives, wrappers, and string handling.

---

### Exercise 1: Implement `equals()`, `hashCode()`, and `toString()`

**Task**: Create a `Person` class with `firstName` (String), `lastName` (String), and `age` (int) fields.

1.  Implement a proper `toString()` method that returns a readable representation of the person's state.
2.  Implement `equals()` to correctly compare two `Person` objects based on their state (all three fields).
3.  Implement `hashCode()` to be consistent with your `equals()` method.
4.  In a `main` method, create a `HashSet<Person>` and add a `Person` object to it. Then, create a *new* `Person` object with the same data and use `set.contains()` to verify that the person is found in the set.

**Goal**: Reinforce the contract between `equals` and `hashCode` and its importance for collections.

---

### Exercise 2: The Autoboxing NPE Trap

**Task**: Write a method that calculates the sum of a `List<Integer>`, but demonstrate how it can fail.

1.  Create a method `int sumList(List<Integer> list)`.
2.  Inside the method, iterate through the list and add each element to a running total.
3.  In your `main` method, create a `List<Integer>` containing a `null` value (e.g., `Arrays.asList(10, 20, null, 30)`).
4.  Call your `sumList` method and observe the `NullPointerException`.
5.  **Bonus**: Refactor the `sumList` method to handle `null` values gracefully (e.g., by treating them as `0`).

**Goal**: Experience the most common bug related to autoboxing and learn to guard against it.

---

### Exercise 3: Efficient String Concatenation

**Task**: Compare the performance of `+` vs. `StringBuilder` for string concatenation in a loop.

1.  Write a method that concatenates a character `n` times using the `+` operator in a loop and returns the resulting `String`.
2.  Write a second method that does the same thing using a `StringBuilder`.
3.  In your `main` method, use `System.currentTimeMillis()` or `System.nanoTime()` to measure how long each method takes to run for a large value of `n` (e.g., 50,000).
4.  Print the execution times and observe the difference.

**Goal**: Prove to yourself why `StringBuilder` is the correct choice for building strings in a loop.

---

### Exercise 4: Understanding Integer Caching

**Task**: Write code to demonstrate the behavior of the `Integer` cache.

1.  In `main`, create four `Integer` variables:
    ```java
    Integer a = 127;
    Integer b = 127;
    Integer c = 128;
    Integer d = 128;
    ```
2.  Compare `a` and `b` using `==` and print the result. Explain why it's `true`.
3.  Compare `c` and `d` using `==` and print the result. Explain why it's `false`.
4.  Compare `c` and `d` using `.equals()` and print the result.

**Goal**: Solidify your understanding of the Integer cache and why `==` is unreliable for comparing wrapper objects.
