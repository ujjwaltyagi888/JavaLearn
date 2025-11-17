# Day 1: Java Basics Deep Refresh

This document covers the foundational concepts required to pass HR and Level-1 technical interviews. We will explore how Java code is compiled and run, the main entry point, packages, access control, essential keywords, and the critical concepts of equality and immutability.

---

### 1. How Java Code is Compiled and Run

Java's "write once, run anywhere" philosophy is enabled by a two-stage process involving a compiler and an interpreter (the Java Virtual Machine).

**Source Code → Bytecode → Execution**

1.  **Writing Code**: You write Java source code in `.java` files.
    ```java
    // Example in a file named MyProgram.java
    public class MyProgram {
        public static void main(String[] args) {
            System.out.println("Hello, World!");
        }
    }
    ```

2.  **Compilation**: The Java compiler (`javac`) compiles the `.java` file into bytecode, which is stored in a `.class` file. Bytecode is a platform-independent, intermediate instruction set.
    ```bash
    # This command creates MyProgram.class
    javac MyProgram.java
    ```

3.  **Execution (The JVM)**: The Java Virtual Machine (JVM) is responsible for running the bytecode.
    *   **Class Loading**: The JVM's Class Loader finds and loads the `.class` files (e.g., `MyProgram.class`) from the disk into memory. It also loads required classes from the Java API.
    *   **Bytecode Verification**: The verifier ensures the bytecode is valid, safe, and doesn't violate access rights or threaten system integrity. This is a key security feature.
    *   **Execution**:
        *   **Interpreter**: The interpreter reads and executes the bytecode instructions one by one. This can be slow.
        *   **Just-In-Time (JIT) Compiler**: To boost performance, the JVM identifies "hot" (frequently executed) code. The JIT compiler translates this bytecode into native machine code on the fly, which runs much faster. Modern JVMs use tiered compilation (C1 and C2 compilers) for optimized performance.

    The `java` command starts the JVM and tells it which class's `main` method to execute.
    ```bash
    # This command tells the JVM to start execution in MyProgram
    java MyProgram
    ```

---

### 2. The `public static void main(String[] args)` Method

This is the non-negotiable entry point for any standard Java application.

*   `public`: So it can be called by the JVM from anywhere.
*   `static`: So the JVM can invoke it without creating an instance of the class. The method belongs to the class itself.
*   `void`: It doesn't return any value to the JVM.
*   `main`: The conventional name the JVM looks for.
*   `String[] args` or `String... args`: A parameter that accepts command-line arguments as an array of strings.

---

### 3. Packages and Access Modifiers

Packages are namespaces used to organize related classes and interfaces, preventing naming conflicts.

**Access Modifiers** control the visibility of classes and their members (fields, methods, constructors).

| Modifier  | Same Class | Same Package | Subclass (Other Pkg) | World (Other Pkg) |
| :-------- | :--------: | :----------: | :------------------: | :---------------: |
| `public`  |    Yes     |     Yes      |         Yes          |        Yes        |
| `protected`|    Yes     |     Yes      |         Yes          |        No         |
| `default` |    Yes     |     Yes      |          No          |        No         |
| `private` |    Yes     |      No      |          No          |        No         |

*   **Top-Level Classes**: Can only be `public` or `default` (package-private). A file can have at most one `public` top-level class.

---

### 4. `final`, `finally`, and `finalize()`

These three are often confused but are completely unrelated.

*   **`final` (Keyword)**: A modifier to restrict modification.
    *   **Variables**: Makes a variable a constant. It must be initialized once, either at declaration or in the constructor. A `final` reference variable cannot be reassigned, but the object it points to can still be modified (if it's mutable).
    *   **Methods**: Prevents the method from being overridden by subclasses.
    *   **Classes**: Prevents the class from being extended (inherited).

*   **`finally` (Block)**: A block used in a `try-catch` statement.
    *   **Guaranteed Execution**: The `finally` block *always* executes after the `try` block, regardless of whether an exception was thrown or caught.
    *   **Use Case**: Essential for releasing resources (e.g., closing file streams or network connections) to prevent leaks. Modern Java encourages using `try-with-resources` for this.

*   **`finalize()` (Method)**: **Deprecated and Dangerous.**
    *   **Historical Purpose**: A method in the `Object` class that the Garbage Collector (GC) would call just before reclaiming an object's memory.
    *   **Why It's Bad**: There is **no guarantee** `finalize()` will ever run. It's unpredictable, can cause performance issues, and leads to unmanageable state.
    *   **Modern Alternative**: Use `try-with-resources` for resource management or the `java.lang.ref.Cleaner` API for more complex cleanup tasks.

---

### 5. `==` vs. `.equals()` vs. `hashCode()`

*   **`==` (Operator)**:
    *   For primitive types (`int`, `char`, etc.): Compares **values**.
    *   For objects (reference types): Compares **memory addresses** (references). It checks if two references point to the exact same object instance.

*   **`.equals()` (Method)**:
    *   Defined in the `Object` class, where its default behavior is the same as `==`.
    *   It is **meant to be overridden** to provide a meaningful comparison of an object's state (logical equality).
    *   Classes like `String`, `Integer`, and `File` override `.equals()` to compare their contents.

*   **`hashCode()` (Method)**:
    *   Returns an `int` hash code value for an object.
    *   **The Contract**:
        1.  If `a.equals(b)` is true, then `a.hashCode()` **must** be the same as `b.hashCode()`.
        2.  If `a.equals(b)` is false, `a.hashCode()` and `b.hashCode()` do **not** have to be different (but it's better if they are to avoid hash collisions).
    *   **Crucial for Collections**: `HashMap`, `HashSet`, and other hash-based collections depend on this contract to function correctly. If you override `.equals()`, you **must** override `hashCode()`.

---

### 6. Immutability

An object is **immutable** if its state cannot be modified after it is created.

**Why is it useful?**
*   **Thread-Safety**: Immutable objects can be shared freely between threads without any need for synchronization.
*   **Predictability**: Their state is constant, making code easier to reason about.
*   **Cache-Friendly**: They are excellent candidates for caching, as their value never changes.
*   **Safe HashMap/HashSet Keys**: You can safely use immutable objects as keys in `HashMap`s or elements in `HashSet`s because their hash code will never change.

**How to create an immutable class:**
1.  Make all fields `private` and `final`.
2.  Do not provide any "setter" methods.
3.  Ensure the class itself is `final` to prevent subclasses from altering its behavior.
4.  If it contains any mutable fields (like a `Date` or a `List`), perform defensive copying in the constructor (for input) and any getter methods (for output).

**Java `record`s (Java 16+)**: A concise way to create simple immutable data carriers. The compiler automatically generates `private final` fields, a canonical constructor, `equals()`, `hashCode()`, and `toString()`.

```java
// A modern, immutable Person class
public record Person(String name, int age) {}
