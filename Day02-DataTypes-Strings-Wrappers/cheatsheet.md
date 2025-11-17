# Day 2: Data Types, Strings, Wrappers - Cheatsheet

A one-page summary of the core concepts for Day 2.

---

### Primitives vs. Reference Types

| Aspect          | Primitive Types (`int`, `double`, etc.) | Reference Types (`String`, `Object`, etc.) |
| :-------------- | :-------------------------------------- | :------------------------------------------ |
| **Storage**     | Value stored directly (stack/heap)      | Reference (address) stored on stack/heap    |
| **Heap Object** | No                                      | Yes, object data is on the heap             |
| **Default Value** | `0`, `false`, `\u0000` (for fields)    | `null`                                      |
| **Can be `null`?** | No                                      | Yes                                         |
| **Methods?**    | No                                      | Yes                                         |

**Java is always pass-by-value**: A copy of the value (for primitives) or a copy of the reference (for objects) is passed to methods.

---

### Wrapper Classes & Autoboxing

*   Every primitive has a wrapper class (`int` -> `Integer`).
*   **Autoboxing**: `Integer i = 10;` (primitive `int` -> `Integer` object).
*   **Unboxing**: `int j = i;` (`Integer` object -> primitive `int`).
*   **`NullPointerException` Trap**: Unboxing a `null` wrapper reference will throw an NPE. `Integer i = null; int j = i; // BOOM!`.
*   **Integer Cache**: `Integer` objects for values **-128 to 127** are cached.
    *   `Integer a = 100, b = 100;` -> `a == b` is `true`.
    *   `Integer c = 200, d = 200;` -> `c == d` is `false`.
*   **Golden Rule**: **Always use `.equals()`** to compare wrapper objects for value equality.

---

### `String` vs. `StringBuilder` vs. `StringBuffer`

| Feature         | `String`                      | `StringBuilder`               | `StringBuffer`                |
| :-------------- | :---------------------------- | :---------------------------- | :---------------------------- |
| **Mutability**  | **Immutable**                 | **Mutable**                   | **Mutable**                   |
| **Thread-Safe** | **Yes** (by being immutable)  | **No**                        | **Yes** (synchronized methods) |
| **Performance** | Slow for modifications        | **Fast**                      | Slower due to sync overhead   |
| **When to Use** | For constant string values.   | Building strings in a single thread (e.g., loops). | Building strings in a multi-threaded environment. |

**Why `String` is Immutable**:
1.  **Security**: Protects sensitive data.
2.  **Thread-Safety**: Safe to share across threads.
3.  **Caching**: Enables the String Pool to save memory.

**String Pool**: A special memory area. String literals (`String s = "abc";`) are stored here. If an identical string exists, the JVM reuses it. `s.intern()` forces a string into the pool.

---

### `equals()`, `hashCode()`, `toString()`

*   **`toString()`**: Return a clear, readable `String` representation of your object's state. Crucial for debugging.
*   **`equals(Object o)`**: Defines logical equality.
    *   Check `this == o`.
    *   Check `o == null || getClass() != o.getClass()`.
    *   Cast `o` and compare the significant fields.
*   **`hashCode()`**: Must be consistent with `equals`.
    *   If `a.equals(b)` is true, `a.hashCode()` **must** be equal to `b.hashCode()`.
    *   **Best Practice**: Use `java.util.Objects.hash(field1, field2, ...)` to implement it easily and correctly.
