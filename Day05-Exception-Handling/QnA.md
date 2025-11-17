# Day 5: Exception Handling - Q&A

This section contains common interview questions about Java's exception handling mechanisms and best practices.

---

### Core Concepts

**Q1: What is the difference between a checked and an unchecked exception?**

**A:**
*   **Checked Exceptions** are subclasses of `Exception` (but not `RuntimeException`). They represent recoverable conditions and must be either caught in a `try-catch` block or declared in the method's `throws` clause. Examples include `IOException` and `SQLException`.
*   **Unchecked Exceptions** are subclasses of `RuntimeException`. They represent programming errors (`NullPointerException`) or unrecoverable failures, and the compiler does not force you to handle them.

**Q2: Can you explain the full exception hierarchy?**

**A:** At the top is the `Throwable` class. Below it are two main branches:
1.  **`Error`**: For serious, unrecoverable system-level problems like `OutOfMemoryError` or `StackOverflowError`. Applications should not try to catch these.
2.  **`Exception`**: For application-level errors. This splits into:
    *   **Checked Exceptions**: All direct subclasses of `Exception`.
    *   **Unchecked (Runtime) Exceptions**: All subclasses of `RuntimeException`.

---

### `try-catch-finally` and `try-with-resources`

**Q3: What is the purpose of the `finally` block? Will it always execute?**

**A:** The `finally` block is used to execute cleanup code (like closing resources) that must run regardless of whether an exception was thrown or not. It will always execute, with two rare exceptions: a call to `System.exit()` or a catastrophic JVM failure.

**Q4: What happens if you `return` from a `finally` block?**

**A:** This is a dangerous anti-pattern. A `return` statement in a `finally` block will **suppress any exception** that was thrown in the `try` or `catch` blocks. The method will exit with the value returned from `finally`, and the original exception will be lost, making debugging incredibly difficult.

**Q5: What is the `try-with-resources` statement and what problem does it solve?**

**A:** Introduced in Java 7, `try-with-resources` is a statement that automatically manages resources that implement the `AutoCloseable` interface. You declare the resource in the `try` parentheses, and the compiler guarantees it will be closed at the end of the block. It solves the problem of resource leaks and verbose `try-finally` blocks that were previously needed for safe resource cleanup.

**Q6: What are "suppressed exceptions"?**

**A:** In a `try-with-resources` block, if an exception is thrown from within the `try` block and another exception is thrown when `close()` is called on the resource, the exception from the `try` block is propagated. The exception from the `close()` method is "suppressed" and attached to the first exception. You can access these suppressed exceptions by calling `e.getSuppressed()` on the caught exception.

---

### Best Practices and Design

**Q7: Why is it a bad practice to catch `java.lang.Exception`?**

**A:** Catching the generic `Exception` is too broad. It catches both checked and unchecked exceptions, hiding the specific type of error that occurred and making it difficult to implement targeted recovery logic. It can also accidentally catch new, unexpected exceptions as the code evolves. It's better to catch specific exception types.

**Q8: What is "exception translation" and why is it useful?**

**A:** Exception translation is the practice of catching a low-level, implementation-specific exception (like a `SQLException`) and re-throwing it as a higher-level, domain-specific exception (like a `DataAccessException`), preserving the original exception as the `cause`. This is useful because it decouples higher-level application layers from the implementation details of lower-level layers.

**Q9: When should you create a custom exception?**

**A:** You should create a custom exception when you need to represent a specific business or application error that is not well-represented by the standard Java exceptions. This makes your code more readable and allows callers to implement specific error-handling logic for that particular failure case.

**Q10: What does it mean to "swallow" an exception, and why is it bad?**

**A:** Swallowing an exception means catching it and then doing nothing with it (i.e., having an empty `catch` block). This is extremely bad practice because it silently hides errors, making it impossible to know that a problem occurred. This can lead to an inconsistent application state and make debugging a nightmare. At a minimum, an exception should be logged.
