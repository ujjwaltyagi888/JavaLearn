# Day 1: Java Basics - Quiz

Test your understanding of the Day 1 topics. Choose the best answer for each question.

---

**1. What is the direct output of the `javac` command?**
a) Machine code
b) A runnable JAR file
c) Java bytecode
d) A text file with compilation errors

**2. Which of the following is NOT a valid `main` method signature?**
a) `public static void main(String... args)`
b) `public static void main(String[] arguments)`
c) `static public void main(String[] args)`
d) `public void main(String[] args)`

**3. A method with `protected` access can be accessed by:**
a) Any class in the same package and any subclass.
b) Only classes in the same package.
c) Only subclasses, regardless of package.
d) Any class in any package.

**4. What is the primary purpose of the `finally` block?**
a) To execute code only when an exception occurs.
b) To return a value from a `try-catch` statement.
c) To execute cleanup code that must run regardless of exceptions.
d) To mark a variable as a constant.

**5. Consider the following code: `final List<String> list = new ArrayList<>(); list.add("hello");` What is the result?**
a) Compilation error because a `final` variable cannot be changed.
b) The code compiles and runs successfully.
c) A runtime exception is thrown.
d) The code compiles, but `add()` does nothing.

**6. If `s1` and `s2` are two `String` objects, and `s1.equals(s2)` is true, which statement is also guaranteed to be true?**
a) `s1 == s2`
b) `s1.hashCode() == s2.hashCode()`
c) `s1` and `s2` are the same object.
d) None of the above.

**7. Why should you override `hashCode()` when you override `equals()`?**
a) To ensure correct behavior in hash-based collections like `HashMap`.
b) To improve the performance of `==`.
c) It's a syntax requirement; the code won't compile otherwise.
d) To allow the object to be garbage collected.

**8. Which of these is NOT a characteristic of an immutable object?**
a) All fields are `private` and `final`.
b) It provides public "setter" methods.
c) The class is declared `final`.
d) It is inherently thread-safe.

**9. What happens if you try to compile a `.java` file with two `public` top-level classes?**
a) It compiles successfully.
b) It compiles, but with a warning.
c) It results in a compilation error.
d) It results in a runtime error.

**10. What is the modern, recommended way to manage resources like files or database connections?**
a) Calling `System.gc()` manually.
b) Relying on the `finalize()` method.
c) Using a `try-catch-finally` block to close them.
d) Using a `try-with-resources` statement.

---
### Answers

1.  **c) Java bytecode**. The compiler transforms `.java` files into `.class` files containing bytecode.
2.  **d) `public void main(String[] args)`**. The `main` method must be `static` so the JVM can call it without creating an object.
3.  **a) Any class in the same package and any subclass**. This is the definition of `protected` access.
4.  **c) To execute cleanup code that must run regardless of exceptions**. The `finally` block guarantees execution.
5.  **b) The code compiles and runs successfully**. The `final` keyword on a reference variable prevents reassignment of the reference (`list = ...`), not mutation of the object it points to.
6.  **b) `s1.hashCode() == s2.hashCode()`**. This is part of the contract between `equals()` and `hashCode()`. `s1 == s2` is not guaranteed, as they could be two different objects with the same content.
7.  **a) To ensure correct behavior in hash-based collections like `HashMap`**. These collections rely on the `hashCode()` contract to place and retrieve objects correctly.
8.  **b) It provides public "setter" methods**. Setters are used to modify an object's state, which is forbidden in an immutable object.
9.  **c) It results in a compilation error**. A single source file can have at most one `public` top-level class.
10. **d) Using a `try-with-resources` statement**. This syntax, introduced in Java 7, ensures that resources implementing `AutoCloseable` are automatically closed, making code safer and cleaner than a manual `finally` block.
