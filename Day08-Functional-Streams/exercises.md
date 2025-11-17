# Day 8: Functional Programming - Exercises

These exercises will provide hands-on practice with Java's functional programming features.

---

### Exercise 1: Introduction to Streams

**Task**: Given a list of integers, use a stream to find all the even numbers, multiply each by 2, and collect the results into a new list.

1.  Start with a `List<Integer>` containing numbers from 1 to 10.
2.  Create a stream from the list.
3.  Use the `filter()` operation to keep only the even numbers.
4.  Use the `map()` operation to multiply each remaining number by 2.
5.  Use the `collect(Collectors.toList())` operation to gather the results into a new list.
6.  Print the final list. (Expected output: `[4, 8, 12, 16, 20]`)

**Goal**: Understand the basic `filter`, `map`, and `collect` pipeline.

---

### Exercise 2: `flatMap`

**Task**: Given a list of sentences (strings), create a list of all the unique words.

1.  Start with a `List<String>` where each string is a sentence (e.g., `["hello world", "java streams"]`).
2.  Create a stream from the list.
3.  Use `flatMap()` to transform each sentence into a stream of its words. You will need `Arrays.stream(sentence.split(" "))` inside your `flatMap`.
4.  Use the `distinct()` operation to keep only the unique words.
5.  Collect the results into a `List<String>`.
6.  Print the final list of unique words.

**Goal**: Understand the difference between `map` and `flatMap` for one-to-many transformations.

---

### Exercise 3: `Collectors.groupingBy`

**Task**: Given a list of `Person` objects, group them by their city.

1.  Create a `Person` class with `name` (String) and `city` (String) fields.
2.  Create a list of `Person` objects with people from different cities (e.g., "New York", "London", "Tokyo").
3.  Use a stream and the `Collectors.groupingBy()` collector to group the people into a `Map<String, List<Person>>`.
4.  Print the resulting map.

**Goal**: Learn how to use `groupingBy` to categorize objects.

---

### Exercise 4: `Optional` Best Practices

**Task**: Refactor a method that returns `null` to use `Optional` instead.

1.  Create a method `findUserById(String id)` that simulates looking up a user in a database.
    *   If the ID is "123", return a new `User` object.
    *   Otherwise, return `null`.
2.  In `main`, call this method and use an `if (user != null)` check to handle the result.
3.  **Refactor**: Change the method signature to `Optional<User> findUserById(String id)`.
    *   If found, return `Optional.of(user)`.
    *   If not found, return `Optional.empty()`.
4.  In `main`, call the new method and use `orElse()` or `ifPresent()` to handle the result idiomatically, without any `null` checks.

**Goal**: Understand how to use `Optional` to create cleaner, safer APIs.

---

### Exercise 5: `reduce`

**Task**: Use the `reduce()` operation to find the sum of a list of integers.

1.  Start with a `List<Integer>`.
2.  Use a stream and the `reduce()` method to calculate the sum. You will need to provide an "identity" (the starting value, which is 0 for a sum) and a `BinaryOperator` (the lambda to add two numbers, e.g., `(a, b) -> a + b` or `Integer::sum`).
3.  Print the result.

**Goal**: Understand the basics of the `reduce` operation for aggregating stream elements into a single value.
