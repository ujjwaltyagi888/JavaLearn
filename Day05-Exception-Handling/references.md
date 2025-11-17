# Day 5: Exception Handling - References

This file contains links to official documentation and high-quality articles for a deeper understanding of Java's exception handling features and best practices.

---

### Official Oracle/Java Documentation

1.  **Lesson: Exceptions (The Java™ Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/essential/exceptions/index.html](https://docs.oracle.com/javase/tutorial/essential/exceptions/index.html)
    *   This is the main entry point for Oracle's official tutorial on exceptions. It covers everything from the basics of `try-catch-finally` to more advanced topics.

2.  **The `try-with-resources` Statement (The Java™ Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html](https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html)
    *   The official guide on the modern, preferred way to handle resources, including details on suppressed exceptions.

3.  **`Throwable` Class API Documentation (Java SE 17)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Throwable.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Throwable.html)
    *   The API documentation for the root of the exception hierarchy. It details important methods like `getCause()`, `getSuppressed()`, and `addSuppressed()`.

4.  **`AutoCloseable` Interface API Documentation (Java SE 17)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/AutoCloseable.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/AutoCloseable.html)
    *   The interface that enables the `try-with-resources` feature.

---

### Seminal Books

1.  **Effective Java, 3rd Edition by Joshua Bloch**
    *   **Item 70**: Use checked exceptions for recoverable conditions and runtime exceptions for programming errors.
    *   **Item 71**: Avoid unnecessary use of checked exceptions.
    *   **Item 72**: Favor the use of standard exceptions.
    *   **Item 73**: Throw exceptions appropriate to the abstraction.
    *   **Item 75**: Include failure-capture information in detail messages.
    *   **Item 77**: Don't ignore exceptions.

2.  **Clean Code by Robert C. Martin ("Uncle Bob")**
    *   **Chapter 7: Error Handling**: This chapter is dedicated to best practices, such as using unchecked exceptions, providing context with exceptions, defining exception classes in terms of a caller's needs, and not returning `null`.

---

### Recommended Third-Party Articles

1.  **Baeldung: Exceptions in Java**
    *   [https://www.baeldung.com/java-exceptions](https://www.baeldung.com/java-exceptions)
    *   A comprehensive overview of the exception hierarchy, creating custom exceptions, and common keywords.

2.  **Baeldung: Java — Checked vs. Unchecked Exceptions**
    *   [https://www.baeldung.com/java-checked-unchecked-exceptions](https://www.baeldung.com/java-checked-unchecked-exceptions)
    *   A clear, practical guide on when to choose one over the other.

3.  **Baeldung: Java `try-with-resources`**
    *   [https://www.baeldung.com/java-try-with-resources](https://www.baeldung.com/java-try-with-resources)
    *   Provides excellent examples of the feature, including how suppressed exceptions work with multiple resources.

4.  **Java Code Geeks: Java Best Practices – Exception Handling**
    *   [https://www.javacodegeeks.com/2013/07/java-best-practices-exception-handling.html](https://www.javacodegeeks.com/2013/07/java-best-practices-exception-handling.html)
    *   A good summary of practical do's and don'ts for professional development.
