# Day 5: Exception Handling - Exercises

These exercises will provide hands-on practice with Java's exception handling mechanisms and best practices.

---

### Exercise 1: `try-with-resources`

**Task**: Create a simple resource that implements `AutoCloseable` and use it with a `try-with-resources` block.

1.  Create a class `FileHandle` that implements `AutoCloseable`.
    *   The constructor should print "FileHandle opened."
    *   The `close()` method should print "FileHandle closed."
    *   Add a method `read()` that prints "Reading from FileHandle."
2.  In a `main` method, create an instance of `FileHandle` inside a `try-with-resources` statement and call its `read()` method.
3.  Observe that the "closed" message is printed automatically.

**Goal**: Understand the basic mechanics and benefit of `try-with-resources`.

---

### Exercise 2: Suppressed Exceptions

**Task**: Demonstrate how suppressed exceptions work in a `try-with-resources` block.

1.  Create a class `FailingResource` that implements `AutoCloseable`.
    *   The constructor should print "FailingResource opened."
    *   The `close()` method should throw a `new IllegalStateException("Failed to close resource.")`.
    *   Add a method `work()` that throws a `new RuntimeException("Work failed.")`.
2.  In `main`, use this resource in a `try-with-resources` block and call `work()`.
3.  Catch the primary exception (`RuntimeException`) and use `e.getSuppressed()` to find and print the details of the suppressed `IllegalStateException`.

**Goal**: See how `try-with-resources` preserves all error information when both the `try` block and the `close()` method fail.

---

### Exercise 3: Custom Exceptions and Exception Translation

**Task**: Create a custom exception and use it to translate a lower-level exception.

1.  Create a custom **checked** exception named `DataProcessingException` that extends `Exception`. It should have a constructor that accepts a message and a cause.
2.  Create a `Parser` class with a method `parse(String data)` that can throw a `NumberFormatException` (an unchecked exception) if the data is not a valid number.
3.  Create a `DataService` class with a method `processData(String data) throws DataProcessingException`.
    *   Inside this method, call the `parser.parse()` method within a `try-catch` block.
    *   If a `NumberFormatException` is caught, **translate** it by throwing a `new DataProcessingException("Invalid data format", e)`, where `e` is the caught exception.
4.  In `main`, call `processData` with invalid data and catch the `DataProcessingException`. Print its message and its cause.

**Goal**: Practice creating custom exceptions and decoupling service layers by translating low-level errors into meaningful domain exceptions.

---

### Exercise 4: The `finally-return` Pitfall

**Task**: Write a small program to demonstrate why returning from a `finally` block is dangerous.

1.  Create a method that returns an `int`.
2.  Inside a `try` block, throw a `new RuntimeException("Original error!")`.
3.  In the `finally` block, `return 42;`.
4.  In `main`, call this method inside a `try-catch` block that catches `RuntimeException`.
5.  Observe that the exception is never caught and the method successfully returns `42`. Discuss why this is a problem.

**Goal**: Internalize the rule to never `return` from a `finally` block.

---

### Exercise 5: Handling `InterruptedException`

**Task**: Correctly handle `InterruptedException`.

1.  Create a `Runnable` task that enters a loop and calls `Thread.sleep(1000)`.
2.  In the `catch (InterruptedException e)` block, do two things:
    *   Print a message like "Task was interrupted."
    *   Restore the interrupted status by calling `Thread.currentThread().interrupt()`.
3.  In `main`, start this task on a new `Thread`.
4.  Let the main thread sleep for a short time (e.g., 500ms) and then call `thread.interrupt()` on the new thread.
5.  Observe that the task's message is printed and the thread stops cleanly.

**Goal**: Learn the correct pattern for handling `InterruptedException` to ensure cooperative thread cancellation works as intended.
