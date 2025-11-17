# Day 5: Exception Handling - Quiz

Test your understanding of Java's exception handling. Choose the best answer for each question.

---

**1. Which of these is a checked exception?**
a) `NullPointerException`
b) `IllegalArgumentException`
c) `IOException`
d) `StackOverflowError`

**2. What is the primary purpose of the `throws` keyword in a method signature?**
a) To throw a new exception.
b) To catch an exception.
c) To declare that the method might throw a specific checked exception.
d) To create a custom exception.

**3. What happens if an exception is thrown in a `try` block and there is a `return` statement in the `finally` block?**
a) The exception is propagated after the `finally` block returns.
b) The exception is suppressed, and the value from the `finally` block is returned.
c) It results in a compilation error.
d) The `finally` block is skipped.

**4. For a class to be used in a `try-with-resources` statement, it must implement:**
a) `Serializable`
b) `AutoCloseable`
c) `Runnable`
d) `Comparable`

**5. If an exception is thrown inside a `try-with-resources` block, and another exception is thrown from the `close()` method, what happens?**
a) The exception from the `close()` method is propagated.
b) Both exceptions are lost.
c) The exception from the `try` block is propagated, and the `close()` exception is suppressed.
d) The program terminates immediately.

**6. What is the best practice for handling a caught exception?**
a) Leave the `catch` block empty.
b) Print the stack trace and continue.
c) Log the exception with context and either recover or re-throw it as a more appropriate exception.
d) Catch the generic `Exception` type to handle all cases.

**7. When is it appropriate to create a custom exception?**
a) For every `if` statement that fails.
b) To represent a specific business rule violation that is not covered by standard exceptions.
c) To avoid using `try-catch` blocks.
d) To wrap all `NullPointerExceptions`.

**8. Catching `Error` or its subclasses is generally:**
a) A good practice for robust applications.
b) Required by the compiler.
c) Discouraged, as `Error`s represent serious, unrecoverable system problems.
d) The only way to handle memory issues.

**9. What is the correct way to handle `InterruptedException`?**
a) Swallow it in an empty `catch` block.
b) Convert it to a `RuntimeException`.
c) Restore the interrupted status by calling `Thread.currentThread().interrupt()`.
d) Log it and continue the loop.

**10. What does "exception translation" refer to?**
a) Converting an exception's message to a different language.
b) Catching a low-level exception and re-throwing it as a higher-level, domain-specific exception.
c) Using `if-else` blocks instead of exceptions.
d) Printing the exception's stack trace to the console.

---
### Answers

1.  **c) `IOException`**. The others are an unchecked exception, an unchecked exception, and an error, respectively.
2.  **c) To declare that the method might throw a specific checked exception**. This forces the caller to handle it.
3.  **b) The exception is suppressed, and the value from the `finally` block is returned**. This is a dangerous anti-pattern.
4.  **b) `AutoCloseable`**. This interface (or its sub-interface `Closeable`) is required for the automatic resource management feature.
5.  **c) The exception from the `try` block is propagated, and the `close()` exception is suppressed**. This ensures the primary error is not lost.
6.  **c) Log the exception with context and either recover or re-throw it as a more appropriate exception**. This ensures errors are not hidden and can be debugged.
7.  **b) To represent a specific business rule violation that is not covered by standard exceptions**. This improves code readability and allows for specific error handling.
8.  **c) Discouraged, as `Error`s represent serious, unrecoverable system problems**. The application is not expected to handle these.
9.  **c) Restore the interrupted status by calling `Thread.currentThread().interrupt()`**. This respects the contract of thread interruption.
10. **b) Catching a low-level exception and re-throwing it as a higher-level, domain-specific exception**. This decouples application layers.
