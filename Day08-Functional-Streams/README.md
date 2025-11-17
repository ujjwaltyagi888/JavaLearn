# Day 8: Functional Programming with Lambdas and Streams

This section introduces modern Java features for functional programming, including lambda expressions, method references, functional interfaces, the `Optional` type, and the powerful Stream API for data processing.

---

### 1. Lambda Expressions

A lambda expression is a short block of code that takes in parameters and returns a value. They are anonymous functions that allow you to treat functionality as a method argument, or to implement a functional interface concisely.

**Syntax**: `(parameters) -> expression` or `(parameters) -> { statements; }`

```java
// A lambda expression that takes two integers and returns their sum
(int a, int b) -> a + b;

// A lambda that takes a string and prints it
(String s) -> System.out.println(s);
```

### 2. Functional Interfaces

A functional interface is an interface that contains **exactly one abstract method**. They are the target type for lambda expressions and method references. Java provides many built-in functional interfaces in the `java.util.function` package.

**Key Functional Interfaces**:
*   **`Predicate<T>`**: `boolean test(T t)` - Represents a boolean-valued function of one argument. (e.g., `s -> s.isEmpty()`)
*   **`Function<T, R>`**: `R apply(T t)` - Represents a function that accepts one argument and produces a result. (e.g., `s -> s.length()`)
*   **`Consumer<T>`**: `void accept(T t)` - Represents an operation that accepts a single input argument and returns no result. (e.g., `s -> System.out.println(s)`)
*   **`Supplier<T>`**: `T get()` - Represents a supplier of results. (e.g., `() -> new ArrayList<>()`)
*   **`UnaryOperator<T>`**: `T apply(T t)` - A `Function` where the input and output types are the same.
*   **`BinaryOperator<T>`**: `T apply(T t1, T t2)` - Represents an operation upon two operands of the same type, producing a result of the same type.

### 3. Method References

Method references are a shorthand syntax for a lambda expression that executes just one method.

*   **Static method reference**: `ClassName::methodName` (e.g., `String::valueOf`)
*   **Instance method reference of a particular object**: `object::methodName` (e.g., `myString::length`)
*   **Instance method reference of an arbitrary object of a particular type**: `ClassName::methodName` (e.g., `String::isEmpty`)
*   **Constructor reference**: `ClassName::new` (e.g., `ArrayList::new`)

### 4. `Optional`

`Optional<T>` is a container object which may or may not contain a non-null value. It is designed to avoid `NullPointerException` and to create cleaner, more expressive APIs where a return value might be absent.

**Common Anti-patterns**:
*   Do not use `Optional` as a field in a class.
*   Do not use `Optional` as a parameter to a method.
*   Avoid calling `.get()` without first calling `.isPresent()`. Prefer methods like `orElse()` or `orElseThrow()`.

**Best Practices**:
```java
// Good: Provide a default value
String value = optional.orElse("default");

// Good: Compute a default value only if needed
String value = optional.orElseGet(() -> computeDefault());

// Good: Throw an exception if not present
String value = optional.orElseThrow(() -> new NoSuchElementException());

// Good: Transform the value if it's present
optional.map(String::toUpperCase).ifPresent(System.out::println);
```

### 5. Stream API

A stream is a sequence of elements from a source that supports aggregate operations. Streams do not store elements; they are computed on demand.

**The Stream Pipeline**:
1.  **Source**: A collection, an array, a generator function, or an I/O channel.
2.  **Intermediate Operations**: These are lazy operations that return a new stream. They are not executed until a terminal operation is invoked.
    *   `map(Function<T, R>)`: Transforms each element.
    *   `filter(Predicate<T>)`: Selects elements that match a criteria.
    *   `flatMap(Function<T, Stream<R>>)`: Transforms each element into a stream of other objects, and then "flattens" all the resulting streams into one.
    *   `sorted()`: Sorts the stream.
    *   `distinct()`: Returns a stream with unique elements.
3.  **Terminal Operation**: This is an eager operation that produces a result or a side-effect. It triggers the processing of the stream.
    *   `forEach(Consumer<T>)`: Performs an action for each element.
    *   `collect(Collector<T, A, R>)`: Reduces the stream to a result container, such as a `List`, `Set`, or `Map`.
    *   `reduce()`: Performs a reduction on the elements of the stream.
    *   `findFirst()`, `findAny()`: Returns an `Optional` describing the first element.
    *   `anyMatch()`, `allMatch()`, `noneMatch()`: Returns a boolean.

**Example**:
```java
List<String> names = List.of("Alice", "Bob", "Charlie", "Anna");

List<String> result = names.stream()
    .filter(name -> name.startsWith("A")) // Select names starting with "A"
    .map(String::toUpperCase)             // Convert them to uppercase
    .sorted()                             // Sort them
    .collect(Collectors.toList());        // Collect the results into a new list

// result will be ["ALICE", "ANNA"]
```

### 6. Parallel Streams

You can process a stream in parallel by calling `.parallelStream()` or `.parallel()` on an existing stream.

**Warning**: Parallel streams should be used with caution.
*   They are only effective on large datasets where the processing of each element is independent and computationally expensive.
*   They are not suitable for tasks with shared mutable state, as this can lead to data races and incorrect results.
*   The overhead of coordinating threads can make parallel streams slower than sequential streams for simple or small tasks.
