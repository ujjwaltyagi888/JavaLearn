# Day 9: Concurrency - References

This file contains links to official documentation and high-quality articles for a deeper understanding of Java's concurrency features.

---

### Official Oracle/Java Documentation

1.  **Lesson: Concurrency (The Java™ Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/essential/concurrency/index.html](https://docs.oracle.com/javase/tutorial/essential/concurrency/index.html)
    *   The main entry point for Oracle's official tutorial on concurrency, covering threads, synchronization, and high-level concurrency objects.

2.  **The `java.util.concurrent` Package (Java SE 17 API)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.util.concurrent/package-summary.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.util.concurrent/package-summary.html)
    *   The API documentation for the core concurrency utilities, including `ExecutorService`, `Future`, `locks`, and `atomic` variables.

3.  **`CompletableFuture` Class API Documentation (Java SE 17)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/CompletableFuture.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/concurrent/CompletableFuture.html)
    *   The official API documentation for `CompletableFuture`.

4.  **Java Memory Model (JSR-133 FAQ)**
    *   [https://www.cs.umd.edu/~pugh/java/memoryModel/jsr133-faq.html](https://www.cs.umd.edu/~pugh/java/memoryModel/jsr133-faq.html)
    *   A deep, technical explanation of the Java Memory Model, `volatile`, and the `happens-before` relationship.

---

### Seminal Books

1.  **Java Concurrency in Practice by Brian Goetz, et al.**
    *   **ISBN**: 978-0321349606
    *   This is the definitive guide to concurrency in Java. It provides a deep and thorough understanding of the theory and practice of building robust, concurrent applications.

2.  **Effective Java, 3rd Edition by Joshua Bloch**
    *   **Chapter 11: Concurrency**: This chapter contains essential advice, including items on synchronizing access to shared mutable data, preferring concurrency utilities to `wait` and `notify`, and using `Executor` and `Stream` for concurrent tasks.

---

### Recommended Third-Party Articles

1.  **Baeldung: A Guide to the `ExecutorService`**
    *   [https://www.baeldung.com/java-executor-service-tutorial](https://www.baeldung.com/java-executor-service-tutorial)
    *   A practical guide to using thread pools, submitting tasks, and handling `Future` results.

2.  **Baeldung: `synchronized` vs. `volatile` in Java**
    *   [https://www.baeldung.com/java-volatile-vs-synchronized](https://www.baeldung.com/java-volatile-vs-synchronized)
    *   A clear explanation of the differences in what each keyword guarantees.

3.  **Baeldung: Guide to `CompletableFuture`**
    *   [https://www.baeldung.com/java-completablefuture](https://www.baeldung.com/java-completablefuture)
    *   A comprehensive tutorial on how to use `CompletableFuture` for asynchronous programming, with many examples.

4.  **Jenkov's Java Concurrency Tutorials**
    *   [http://tutorials.jenkov.com/java-concurrency/index.html](http://tutorials.jenkov.com/java-concurrency/index.html)
    *   A series of well-written tutorials covering a wide range of concurrency topics, from the basics to more advanced concepts.

5.  **Vogella: Java Concurrency and Multithreading Tutorial**
    *   [https://www.vogella.com/tutorials/JavaConcurrency/article.html](https://www.vogella.com/tutorials/JavaConcurrency/article.html)
    *   Another excellent, comprehensive tutorial with practical examples.
