# Day 2: Data Types, Strings, and Wrappers - Q&A

This section contains common interview questions about Java's data types, wrapper classes, and string handling.

---

### Primitives and Wrappers

**Q1: What is the main difference between a primitive type and a reference type?**

**A:**
*   **Primitives** (`int`, `double`, etc.) hold their values directly in memory (on the stack for local variables). They are not objects and have no methods.
*   **Reference Types** (`String`, `Object`, etc.) hold a reference (a memory address) that points to an object on the heap. The variable itself does not store the object's data.

**Q2: What is autoboxing and unboxing? Give an example of where unboxing can cause an issue.**

**A:**
*   **Autoboxing** is the automatic conversion of a primitive type to its corresponding wrapper class object (e.g., `int` to `Integer`).
*   **Unboxing** is the reverse, converting a wrapper object back to a primitive (e.g., `Integer` to `int`).

The most common issue is a `NullPointerException` during unboxing. If an `Integer` reference is `null`, trying to assign it to a primitive `int` will throw an NPE because the JVM tries to call `.intValue()` on a `null` reference.
```java
Integer myScore = null;
int score = myScore; // Throws NullPointerException
```

**Q3: Explain Integer caching in Java.**

**A:** To improve performance and save memory, Java caches a small pool of `Integer` objects. By default, this cache holds values from -128 to 127. When you autobox an `int` within this range, you get a reference to an object from this cache. As a result, comparing two `Integer` objects within this range using `==` will return `true`, while comparing objects outside this range will return `false` because new objects are created. This is why you must always use `.equals()` to compare wrapper objects for value equality.

---

### String Handling

**Q4: Why are strings in Java immutable?**

**A:** Strings are immutable for several key reasons:
1.  **Security**: Immutable strings are safe to use as parameters for sensitive operations (like file paths or network hostnames) because their value cannot be changed after validation.
2.  **Thread-Safety**: Since their state cannot be changed, strings can be shared freely across multiple threads without any risk of data corruption, eliminating the need for synchronization.
3.  **Caching (String Pool)**: Immutability allows the JVM to maintain a string pool. When a string literal is created, the JVM can return a reference to an existing, identical string from the pool instead of creating a new object, which saves a significant amount of memory.

**Q5: What's the difference between `String`, `StringBuilder`, and `StringBuffer`? When would you use each?**

**A:**
*   **`String`**: Is **immutable**. Use it for any text value that will not change. It is thread-safe due to its immutability.
*   **`StringBuilder`**: Is **mutable** and **not thread-safe**. It is the most performant option for building or modifying strings in a single-threaded environment (e.g., concatenating strings in a loop).
*   **`StringBuffer`**: Is **mutable** and **thread-safe**. Its methods are `synchronized`. Use it only when a string needs to be modified by multiple threads simultaneously. Its performance is lower than `StringBuilder` due to the synchronization overhead.

**Q6: What does the `intern()` method on a String do?**

**A:** The `intern()` method returns a canonical representation for the string object. When you call `intern()`, it checks the string pool. If a string with the same content is already in the pool, a reference to that string is returned. If not, the string is added to the pool, and a reference to it is returned. This is useful for ensuring that two strings with the same content are the exact same object, which can save memory in specific scenarios.

---

### General Concepts

**Q7: Is Java "pass-by-value" or "pass-by-reference"?**

**A:** Java is strictly **pass-by-value**.
*   When you pass a **primitive type** to a method, a copy of its value is passed. Changes to that value inside the method do not affect the original variable.
*   When you pass an **object reference** to a method, a copy of the *reference* (the memory address) is passed. The original reference and the copy both point to the *same object*. Therefore, while you can't change where the original reference points, you can modify the state of the object it points to, and those changes will be visible outside the method.
