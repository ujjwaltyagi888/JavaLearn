# Day 1: Java Basics - Q&A

This section contains common interview questions related to Java basics, designed to test your core understanding.

---

### Core Concepts

**Q1: Can you explain the process of how a Java program is executed, from a `.java` file to the final output?**

**A:** It's a two-stage process:
1.  **Compilation**: The Java compiler (`javac`) takes the human-readable `.java` source file and compiles it into a platform-independent `.class` file containing bytecode.
2.  **Execution**: The Java Virtual Machine (JVM) then takes over. It loads the `.class` file, verifies the bytecode for security and correctness, and then interprets it. For performance, the JVM's Just-In-Time (JIT) compiler identifies frequently run sections of bytecode and compiles them into native machine code, which runs much faster. The `java` command initiates this execution process.

**Q2: What does `public static void main(String[] args)` mean, and why is it structured this way?**

**A:** This is the main entry point for a Java application.
*   `public`: It's visible to the JVM, which exists outside of the project's packages.
*   `static`: It allows the JVM to call the method without creating an instance of the class. It belongs to the class itself.
*   `void`: The method does not return any value to the JVM.
*   `main`: This is the default method name the JVM searches for.
*   `String[] args`: This parameter accepts any command-line arguments passed to the program as an array of strings.

**Q3: Can you have a class without a `main` method?**

**A:** Yes, absolutely. A class is just a blueprint. You only need a `main` method in the specific class that serves as the entry point for your application. Helper classes, domain objects, and library classes will not have a `main` method.

---

### Keywords and Modifiers

**Q4: What's the difference between `final`, `finally`, and `finalize()`?**

**A:** They are completely unrelated concepts.
*   **`final`** is a keyword used to apply restrictions. A `final` class cannot be subclassed, a `final` method cannot be overridden, and a `final` variable can only be assigned once.
*   **`finally`** is a block used in `try-catch` statements. It guarantees that a block of code will be executed, regardless of whether an exception is thrown. It's used for cleanup, like closing resources.
*   **`finalize()`** is a deprecated method from the `Object` class. The garbage collector was supposed to call it before reclaiming an object, but its execution was never guaranteed. It should not be used in modern code; `try-with-resources` or the `Cleaner` API are the correct replacements.

**Q5: Explain Java's access modifiers.**

**A:**
*   `public`: Accessible from any other class in any package.
*   `protected`: Accessible within the same package, or by subclasses in a different package.
*   `default` (package-private): Accessible only by classes within the same package. This is the access level you get if you don't specify a modifier.
*   `private`: Accessible only within the same class.

---

### Equality and Immutability

**Q6: What is the difference between `==` and `.equals()`?**

**A:**
*   `==` is an operator that compares references for objects (are they the same object in memory?) and values for primitives (are the values identical?).
*   `.equals()` is a method that is intended to compare the logical state of two objects (do they represent the same value?). The default implementation in the `Object` class just uses `==`, so classes like `String` and `Integer` must override it to provide meaningful content comparison.

**Q7: If you override `.equals()`, what other method must you override? Explain the contract.**

**A:** You **must** override `hashCode()`. The contract is:
1.  If two objects are equal according to `.equals()`, then they **must** have the same hash code.
2.  If two objects are not equal, they are not required to have different hash codes, but it is highly recommended for performance in hash-based collections like `HashMap`.
If you break this contract, your objects will not behave correctly when stored in `HashMap`s or `HashSet`s.

**Q8: What is an immutable object, and why is it beneficial?**

**A:** An immutable object is one whose state cannot be changed after it has been created.
**Benefits**:
*   **Thread-Safety**: They can be safely shared among multiple threads without synchronization, as their state will never be corrupted.
*   **Predictability**: Code is easier to reason about because you know the object's state will not change unexpectedly.
*   **Caching**: They are perfect for caching since their value is constant.
*   **Collection Keys**: They make excellent keys for `HashMap`s and elements in `HashSet`s because their hash code is guaranteed to be stable.

**Q9: How do you create an immutable class?**

**A:**
1.  Declare all fields `private` and `final`.
2.  Don't provide any setter methods.
3.  Make the class `final` so it cannot be subclassed.
4.  If the class has any fields that are mutable objects (e.g., a `java.util.Date`), you must make defensive copies of them in the constructor and in any getter methods.
5.  Alternatively, use a Java `record`, which handles this for you concisely.
