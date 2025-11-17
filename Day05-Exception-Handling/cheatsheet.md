# Day 5: Exception Handling - Cheatsheet

A one-page summary of Java's exception handling mechanisms and best practices.

---

### Exception Hierarchy

*   **`Throwable`**: The root class.
    *   **`Error`**: Serious, unrecoverable system errors (`OutOfMemoryError`, `StackOverflowError`). Don't catch these.
    *   **`Exception`**: Application-level errors.
        *   **Checked Exceptions**: Subclasses of `Exception` (but not `RuntimeException`). Must be caught or declared (`throws`). Use for recoverable conditions (`IOException`).
        *   **Unchecked (Runtime) Exceptions**: Subclasses of `RuntimeException`. Not required to be caught. Use for programming errors (`NullPointerException`, `IllegalArgumentException`).

---

### Core Keywords

*   **`try`**: A block of code that might throw an exception.
*   **`catch`**: Handles a specific type of exception.
*   **`finally`**: A block that **always** executes, regardless of exceptions. Used for cleanup.
*   **`throw`**: Used to manually throw an exception object (`throw new MyException();`).
*   **`throws`**: Used in a method signature to declare the checked exceptions it might throw.

---

### Key Interview Traps

*   **`return` in `finally`**: **Never do this.** It will swallow any exception thrown in the `try` or `catch` blocks, hiding the original error.
*   **Empty `catch` Block**: **Never do this.** It's called "swallowing" an exception and it silently hides problems. At a minimum, log the exception.
*   **Catching `Exception` or `Throwable`**: Avoid this. It's too broad and can hide specific error types, making recovery logic difficult. Catch the most specific exception possible.

---

### `try-with-resources` (Java 7+)

The modern, preferred way to handle resources.

*   **Requirement**: The resource must implement `AutoCloseable`.
*   **Benefit**: Guarantees the resource's `close()` method is called automatically, preventing resource leaks.
*   **Suppressed Exceptions**: If both the `try` block and the `close()` method throw an exception, the one from `close()` is "suppressed" and attached to the main exception. Access it with `e.getSuppressed()`.

```java
// Clean, safe, and automatic resource management
try (FileInputStream fis = new FileInputStream("file.txt")) {
    // ... use fis
}
```

---

### Best Practices

*   **Exception Translation**: Catch a low-level exception (e.g., `SQLException`) and wrap it in a higher-level, domain-specific exception (e.g., `DataAccessException`), preserving the original error as the `cause`. This decouples your code.
    ```java
    try {
        // ... database call
    } catch (SQLException e) {
        throw new DataAccessException("Failed to retrieve user", e);
    }
    ```
*   **Custom Exceptions**: Create your own exception classes (extending `Exception` or `RuntimeException`) to model specific business errors. Provide constructors that accept a message and a cause.
*   **`InterruptedException`**: When you catch this, don't swallow it. Restore the interrupted status so that higher-level code can act on it: `Thread.currentThread().interrupt();`
*   **Log Once**: Log exceptions at the application boundary (e.g., controller, job entry point) with meaningful context (like user ID or order ID). Avoid logging the same exception at multiple layers of your application.
