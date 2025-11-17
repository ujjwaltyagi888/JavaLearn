# Day 1: Java Basics - Cheatsheet

A one-page summary of the core concepts covered.

---

### Java Execution Flow

1.  **`YourCode.java`** (Source) → `javac` Compiler → **`YourCode.class`** (Bytecode)
2.  `java` command → **JVM** (Loads, Verifies, Executes) → **Output**
    *   **JIT Compiler** optimizes hot spots by converting bytecode to native code.

---

### `main` Method

The entry point for any Java application.

```java
public static void main(String[] args) {
    // Your code here
}
```

*   **`public`**: Accessible to the JVM.
*   **`static`**: Can be called without creating an object.
*   **`void`**: Returns no value.
*   **`String[] args`**: Receives command-line arguments.

---

### Access Modifiers

| Modifier    | Scope                                         |
| :---------- | :-------------------------------------------- |
| `public`    | Everywhere                                    |
| `protected` | Same package + Subclasses in other packages   |
| `default`   | Same package only                             |
| `private`   | Same class only                               |

---

### `final` vs. `finally` vs. `finalize()`

| Keyword      | Type    | Purpose                                                                |
| :----------- | :------ | :--------------------------------------------------------------------- |
| `final`      | Keyword | **To restrict**: Makes a variable constant, a method non-overridable, or a class non-extendable. |
| `finally`    | Block   | **To guarantee**: A block that always executes after a `try` block, used for resource cleanup. |
| `finalize()` | Method  | **Deprecated**: A method the GC might call before cleanup. Unreliable and should not be used. |

---

### `==` vs. `.equals()`

| Comparison    | Primitives (`int`, `boolean`, etc.) | Objects (`String`, `List`, etc.)                      |
| :------------ | :-------------------------------- | :---------------------------------------------------- |
| `==`          | Compares **values**               | Compares **references** (memory addresses)            |
| `.equals()`   | N/A                               | Compares **logical state** (content), if overridden.  |

**The Golden Rule**: If you override `.equals()`, you **MUST** override `hashCode()`.

*   **`equals()` Contract**: `a.equals(b)` means `a` and `b` are logically the same.
*   **`hashCode()` Contract**: If `a.equals(b)`, then `a.hashCode()` must equal `b.hashCode()`.

---

### Immutability

An object whose state cannot be changed after creation.

**How to create:**
1.  All fields `private` and `final`.
2.  No "setter" methods.
3.  Class is `final`.
4.  Use **defensive copies** for any mutable fields.
5.  Or, use a `record` (Java 16+).

**Why use it?**
*   Thread-safe by nature.
*   Predictable and reliable.
*   Excellent for caching and as keys in `HashMap`s.
