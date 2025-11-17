# Day 2: Data Types, Strings, and Wrapper Classes

This section covers the fundamental building blocks of data in Java: primitive types, their object-oriented counterparts (wrapper classes), and the ubiquitous `String` class.

---

### 1. Primitive vs. Reference Types

Java has two categories of data types:

**Primitive Types**:
*   The most basic data types, not objects.
*   Stored directly on the **stack** (for local variables) or within the object itself on the **heap** (for instance fields).
*   They have default values (like `0`, `false`, `\u0000`) only when they are fields of a class. Local primitive variables must be initialized.
*   **8 Primitives**: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`.

**Reference Types**:
*   Any instantiable class (`String`, `ArrayList`, your own `Person` class), as well as arrays.
*   The variable itself is a **reference** (a memory address) that "points to" an object stored on the **heap**.
*   The default value of a reference type is `null`.
*   When you pass a reference to a method, you are passing a *copy of the reference* (pass-by-value). Both the original and the copy point to the same object, so modifications to the object's state are visible outside the method.

---

### 2. Wrapper Classes and Autoboxing

Every primitive type has a corresponding wrapper class in the `java.lang` package (e.g., `int` -> `Integer`, `char` -> `Character`). These classes "wrap" a primitive value in an object.

**Autoboxing and Unboxing**:
*   **Autoboxing**: The automatic conversion that the Java compiler makes between a primitive type and its corresponding wrapper class.
    ```java
    Integer i = 100; // Autoboxing: compiler converts `int` 100 to `Integer.valueOf(100)`
    ```
*   **Unboxing**: The reverse conversion, from a wrapper class to a primitive type.
    ```java
    int j = i; // Unboxing: compiler converts `Integer i` to `i.intValue()`
    ```

**The NullPointerException Trap**: Unboxing a `null` reference will cause a `NullPointerException`. This is a very common bug.
```java
Integer n = null;
int m = n; // Throws NullPointerException at runtime
```

**Integer Caching**:
*   To save memory, Java caches a pool of `Integer` objects for small values.
*   By default, this range is **-128 to 127**.
*   Within this range, `==` will work for autoboxed integers because they will point to the *same object* from the cache.
*   Outside this range, new objects are created, so `==` will fail.
*   **Rule**: Always use `.equals()` to compare wrapper class instances for value equality.

```java
Integer a = 127;
Integer b = 127;
System.out.println(a == b); // true (from cache)

Integer c = 128;
Integer d = 128;
System.out.println(c == d); // false (new objects created)
```

---

### 3. `String`, `StringBuilder`, and `StringBuffer`

**`String`**:
*   An immutable sequence of characters. Once a `String` object is created, its value cannot be changed.
*   **Why is it immutable?**
    1.  **Security**: Used for parameters in network connections, file paths, etc. Immutability prevents malicious code from changing the value.
    2.  **Thread-Safety**: Can be shared across threads without synchronization.
    3.  **Caching**: The JVM maintains a "string pool" (or string intern pool). When you create a string literal, the JVM checks the pool first. If an identical string exists, it returns a reference to that, saving memory.
*   Concatenating strings in a loop with `+` is very inefficient because it creates a new `String` object in each iteration.

**`StringBuilder`**:
*   A **mutable** sequence of characters.
*   **Not thread-safe**.
*   The correct choice for building strings in a loop or when you need to perform many modifications. It's highly efficient as it modifies an internal character array.

**`StringBuffer`**:
*   A **mutable** sequence of characters.
*   **Thread-safe**. Every public method is `synchronized`.
*   This synchronization adds overhead, making it slower than `StringBuilder`.
*   Use it only when you need to modify a string from multiple threads. In most single-threaded scenarios, `StringBuilder` is preferred.

| Feature         | `String`         | `StringBuilder`    | `StringBuffer`     |
| :-------------- | :--------------- | :----------------- | :----------------- |
| **Mutability**  | Immutable        | Mutable            | Mutable            |
| **Thread-Safe** | Yes              | No                 | Yes                |
| **Performance** | Slow for changes | Fast               | Slower (sync cost) |
| **Use Case**    | Fixed values     | Single-thread edits | Multi-thread edits |

---

### 4. Implementing `toString()`, `equals()`, and `hashCode()`

As discussed in Day 1, these methods from the `Object` class are fundamental for creating well-behaved domain objects.

*   **`toString()`**: Provide a human-readable representation of your object's state. Invaluable for logging and debugging.
*   **`equals()`**: Define logical equality. Check for self, null, class type, and then compare significant fields.
*   **`hashCode()`**: Must be consistent with `equals()`. If `a.equals(b)`, then `a.hashCode()` must equal `b.hashCode()`. Use `Objects.hash()` to easily generate a good hash code from your fields.
