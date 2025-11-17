# Day 2: Data Types, Strings, and Wrappers - References

This file contains links to official documentation and high-quality articles for a deeper dive into Day 2 topics.

---

### Official Oracle/Java Documentation

1.  **Primitive Data Types (The Java™ Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/datatypes.html)
    *   The definitive source on Java's eight primitive types, their sizes, and default values.

2.  **Autoboxing and Unboxing (The Java™ Tutorials)**
    *   [https://docs.oracle.com/javase/tutorial/java/data/autoboxing.html](https://docs.oracle.com/javase/tutorial/java/data/autoboxing.html)
    *   Explains how the compiler handles automatic conversions between primitives and wrapper classes, including common pitfalls.

3.  **The `String` Class (Java™ SE 17 & JDK 17)**
    *   [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html)
    *   The official API documentation for the `String` class, detailing its methods and behavior. Pay close attention to the `intern()` method's description.

4.  **`StringBuilder` and `StringBuffer` API Docs**
    *   **StringBuilder**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuilder.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuilder.html)
    *   **StringBuffer**: [https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuffer.html](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuffer.html)
    *   Comparing the API docs highlights their key difference: `StringBuffer` methods are `synchronized`.

5.  **Java Language Specification (JLS) on Integer Caching**
    *   [https://docs.oracle.com/javase/specs/jls/se17/html/jls-5.html#jls-5.1.7](https://docs.oracle.com/javase/specs/jls/se17/html/jls-5.html#jls-5.1.7)
    *   The JLS formally specifies that autoboxing integers from -128 to 127 must use the same cached object. This is the "source of truth" for this behavior.

---

### Recommended Third-Party Articles

1.  **Baeldung: Comparing `String`, `StringBuilder`, and `StringBuffer`**
    *   [https://www.baeldung.com/string-stringbuilder-stringbuffer](https://www.baeldung.com/string-stringbuilder-stringbuffer)
    *   A clear, practical comparison with performance benchmarks that show the impact of immutability and synchronization.

2.  **Baeldung: Java `Integer.valueOf` Caching**
    *   [https://www.baeldung.com/java-integer-valueof-caching](https://www.baeldung.com/java-integer-valueof-caching)
    *   A focused article explaining how and why Integer caching works, including how to configure the cache size.

3.  **GeeksforGeeks: Is Java "Pass-by-Reference" or "Pass-by-Value"?**
    *   [https://www.geeksforgeeks.org/is-java-pass-by-reference-or-pass-by-value/](https://www.geeksforgeeks.org/is-java-pass-by-reference-or-pass-by-value/)
    *   An excellent, detailed explanation with diagrams that clarifies this common point of confusion for new Java developers.
