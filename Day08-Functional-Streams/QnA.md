# Day 8: Functional Programming - Q&A

This section contains common interview questions about Java's functional programming features, including lambdas, functional interfaces, `Optional`, and the Stream API.

---

### Lambdas, Functional Interfaces, and Method References

**Q1: What is a functional interface?**

**A:** A functional interface is an interface that has **exactly one abstract method**. It can have multiple `default` or `static` methods, but only one method that must be implemented. The `@FunctionalInterface` annotation can be used to ensure this contract is met at compile time. They are the target type for lambda expressions.

**Q2: What is a lambda expression?**

**A:** A lambda expression is a short-hand, anonymous function that can be used to implement a functional interface. It allows you to treat functionality as a method argument, or code as data. The basic syntax is `(parameters) -> expression`.

**Q3: What are the main types of method references?**

**A:** There are four main types:
1.  **Reference to a static method**: `ClassName::staticMethodName`
2.  **Reference to an instance method of a particular object**: `instanceReference::instanceMethodName`
3.  **Reference to an instance method of an arbitrary object of a particular type**: `ClassName::instanceMethodName`
4.  **Reference to a constructor**: `ClassName::new`

**Q4: What are the key differences between `Function`, `Predicate`, and `Consumer`?**

**A:**
*   **`Function<T, R>`**: Takes an argument of type `T` and **returns** a result of type `R`. (e.g., `s -> s.length()`)
*   **`Predicate<T>`**: Takes an argument of type `T` and **returns a `boolean`**. (e.g., `s -> s.isEmpty()`)
*   **`Consumer<T>`**: Takes an argument of type `T` and **returns `void`**. It is used for side-effects, like printing. (e.g., `s -> System.out.println(s)`)

---

### `Optional`

**Q5: What is the purpose of the `Optional` class?**

**A:** `Optional` is a container object that may or may not contain a non-null value. Its purpose is to provide a cleaner, more explicit way to handle cases where a value might be absent, thereby avoiding `NullPointerException`s and verbose `if (value != null)` checks.

**Q6: What is the difference between `orElse()` and `orElseGet()`?**

**A:**
*   **`orElse(T other)`**: The default value provided to `orElse` is **always created**, even if the `Optional` contains a value.
*   **`orElseGet(Supplier<? extends T> other)`**: The `Supplier` function provided to `orElseGet` is **only invoked** if the `Optional` is empty.

Therefore, if creating the default value is an expensive operation, you should always use `orElseGet()` for better performance.

**Q7: Is it a good practice to use `Optional` as a method parameter or a class field?**

**A:** No, this is generally considered an anti-pattern.
*   **Method Parameter**: It forces the caller to wrap every argument in an `Optional`, which is verbose. It's better to use method overloading if you need to represent an optional parameter.
*   **Class Field**: It makes the class less usable because fields of type `Optional` are not `Serializable`. It's better to have a nullable field and return an `Optional` from the getter method.

---

### Stream API

**Q8: What is the difference between intermediate and terminal operations in the Stream API?**

**A:**
*   **Intermediate Operations**: These are "lazy." They do not execute until a terminal operation is called. They return a new stream, allowing you to chain them together to form a pipeline. Examples: `map()`, `filter()`, `sorted()`.
*   **Terminal Operations**: These are "eager." They trigger the execution of the entire stream pipeline and produce a result or a side-effect. A stream cannot be used after a terminal operation has been called on it. Examples: `collect()`, `forEach()`, `reduce()`, `findFirst()`.

**Q9: What is the difference between `map()` and `flatMap()`?**

**A:**
*   **`map()`**: Transforms each element of a stream into **one** other element. For example, a `Stream<String>` becomes a `Stream<Integer>` by mapping each string to its length. (one-to-one transformation)
*   **`flatMap()`**: Transforms each element of a stream into a **stream** of other elements, and then "flattens" all these individual streams into a single, new stream. It's used when each element can map to zero, one, or multiple elements. (one-to-many transformation)

**Q10: What are some important considerations when using parallel streams?**

**A:**
*   **Cost**: Parallel streams have an overhead for thread coordination. They are only beneficial for very large datasets and computationally expensive, independent operations. For simple tasks, they can be slower than sequential streams.
*   **Statefulness**: The lambda expressions used in a parallel stream should be stateless. Any use of shared mutable state will lead to data races and unpredictable results unless proper synchronization is used (which often negates the performance benefit).
*   **Ordering**: Some operations, like `findFirst()`, are slower in a parallel stream because the stream has to maintain order. `findAny()` is a better choice if you don't care which element is returned.
