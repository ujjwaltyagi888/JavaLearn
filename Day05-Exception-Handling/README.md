# Day 5: Exception Handling

This section provides a deep dive into Java's exception handling mechanism, covering the hierarchy, best practices for `try-catch-finally`, the modern `try-with-resources` statement, custom exceptions, and common interview pitfalls.

---

### 1. The Exception Hierarchy

All exceptions in Java inherit from the `java.lang.Throwable` class. The hierarchy is split into two main branches:

*   **`Error`**: Represents serious problems that a reasonable application should not try to catch, such as `OutOfMemoryError` or `StackOverflowError`. These are typically unrecoverable.
*   **`Exception`**: Represents conditions that applications might want to catch. This is further divided into:
    *   **Checked Exceptions**: Subclasses of `Exception` (but not `RuntimeException`). The compiler forces you to handle them by either catching them (`try-catch`) or declaring them in the method signature (`throws`). They are used for predictable, recoverable error conditions (e.g., `IOException`, `SQLException`).
    *   **Unchecked (Runtime) Exceptions**: Subclasses of `RuntimeException`. The compiler does not force you to handle them. They typically indicate programming errors (`NullPointerException`, `IllegalArgumentException`) or unrecoverable environmental issues.

---

### 2. `try-catch-finally` Block

This is the traditional mechanism for handling exceptions.

*   **`try`**: Contains the code that might throw an exception.
*   **`catch`**: Catches and handles a specific type of exception. You can have multiple `catch` blocks for different exception types.
*   **`finally`**: This block **always** executes after the `try` and any `catch` blocks, regardless of whether an exception was thrown. It is used for cleanup code, like closing resources.

**Interview Pitfall: `return` in a `finally` block**
Never return a value from a `finally` block. If an exception was thrown in the `try` block, the `return` statement in `finally` will **swallow the original exception**, making bugs extremely difficult to find.

---

### 3. `try-with-resources` (Java 7+)

The modern, preferred way to handle resources that need to be closed.

*   **Requirement**: The resource must implement the `java.lang.AutoCloseable` interface.
*   **How it works**: You declare the resource inside the `try` parentheses. The resource is automatically closed at the end of the block, in the reverse order of declaration.

```java
// Before Java 7 (manual cleanup)
FileInputStream fis = null;
try {
    fis = new FileInputStream("file.txt");
    // ... work with fis
} finally {
    if (fis != null) {
        fis.close();
    }
}

// With try-with-resources (cleaner and safer)
try (FileInputStream fis = new FileInputStream("file.txt")) {
    // ... work with fis
} // fis is automatically closed here
```

**Suppressed Exceptions**: If an exception is thrown inside the `try` block AND another exception is thrown when closing the resource, the first exception is the one that's propagated. The second one (from `close()`) is "suppressed" and attached to the first. You can retrieve it using `e.getSuppressed()`.

---

### 4. Custom Exceptions

Creating your own exceptions makes your code more readable and allows for specific error handling.

**Best Practices**:
1.  Extend `Exception` for a checked exception or `RuntimeException` for an unchecked one.
2.  Provide two standard constructors: one that takes a `String` message, and another that takes a `String` message and a `Throwable` cause.

```java
// A custom checked exception
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
    public InsufficientFundsException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

---

### 5. Exception Handling Best Practices

*   **Be Specific**: Catch the most specific exception type possible. Avoid catching the generic `Exception` unless at a top-level boundary.
*   **Don't Swallow Exceptions**: Never have an empty `catch` block. At a minimum, log the exception. Swallowing exceptions hides problems.
*   **Exception Translation**: At service boundaries, catch low-level exceptions (like `SQLException`) and wrap them in a more meaningful, domain-specific exception (like `DataAccessException`), preserving the original `cause`. This decouples your application layers.
*   **Log at the Right Level**: Don't log the same exception at every level of the call stack. Log it once at the boundary where it's handled (e.g., in a controller or a job runner) with sufficient context (like user ID, order ID).
*   **Clean Up Resources**: Always use `try-with-resources` for `AutoCloseable` resources to prevent leaks.
*   **Respect `InterruptedException`**: If you catch an `InterruptedException`, don't swallow it. Restore the interrupted status by calling `Thread.currentThread().interrupt()`.
