# Day 1: Java Basics - References

This file contains links to official documentation and high-quality articles to deepen your understanding of the topics covered.

---

### Official Oracle/Java Documentation

1.  **The `main` Method (Java Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/getStarted/application/index.html](https://docs.oracle.com/javase/tutorial/getStarted/application/index.html)
    *   A complete breakdown of the "Hello World!" application, explaining the role of the `main` method.

2.  **Controlling Access to Members of a Class (Java Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html](https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html)
    *   The official guide to access modifiers (`public`, `protected`, `private`, and package-private).

3.  **Immutability and `final` (Java Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/essential/concurrency/immutable.html](https://docs.oracle.com/javase/tutorial/essential/concurrency/immutable.html)
    *   An excellent guide on creating immutable objects and the strategies involved.

4.  **`Object` as a Superclass (covers `equals`, `hashCode`, `finalize`)**
    *   [https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html](https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html)
    *   Explains the most important methods inherited from the `Object` class.

5.  **Java `record`s (JEP 395)**
    *   [https://openjdk.java.net/jeps/395](https://openjdk.java.net/jeps/395)
    *   The official Java Enhancement Proposal for records, the modern way to create immutable data carriers.

6.  **`try-with-resources` Statement (Java Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html](https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html)
    *   The modern replacement for `finally` blocks when dealing with resources.

7.  **`java.lang.ref.Cleaner` API (Java 9+)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/ref/Cleaner.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/ref/Cleaner.html)
    *   The safe, reliable alternative to the deprecated `finalize()` method for managing non-memory resources.

---

### Recommended Third-Party Articles

1.  **Baeldung: `==` vs `.equals()` in Java**
    *   [https://www.baeldung.com/java-equals-hashcode-contracts](https://www.baeldung.com/java-equals-hashcode-contracts)
    *   A very clear, practical guide with code examples explaining the `equals` and `hashCode` contracts.

2.  **Baeldung: The `finalize()` Method in Java**
    *   [https://www.baeldung.com/finalize](https://www.baeldung.com/finalize)
    *   A detailed article explaining why `finalize()` is deprecated and what to use instead.

3.  **GeeksforGeeks: Immutability in Java**
    *   [https://www.geeksforgeeks.org/immutable-class-in-java/](https://www.geeksforgeeks.org/immutable-class-in-java/)
    *   Provides a step-by-step guide to creating your own immutable class, including the concept of defensive copying.
