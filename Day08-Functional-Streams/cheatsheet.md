# Day 8: Functional Programming - Cheatsheet

A one-page summary of Java's lambdas, functional interfaces, `Optional`, and the Stream API.

---

### Core Functional Interfaces (`java.util.function`)

| Interface           | Abstract Method          | Purpose                                        | Example                           |
| :------------------ | :----------------------- | :--------------------------------------------- | :-------------------------------- |
| **`Predicate<T>`**  | `boolean test(T t)`      | A boolean-valued function. Used in `filter()`. | `s -> s.startsWith("A")`          |
| **`Function<T, R>`** | `R apply(T t)`           | Transforms an object. Used in `map()`.         | `s -> s.length()`                 |
| **`Consumer<T>`**   | `void accept(T t)`       | Consumes an object (side-effects). Used in `forEach()`. | `s -> System.out.println(s)`      |
| **`Supplier<T>`**   | `T get()`                | Supplies an object.                            | `() -> new ArrayList<>()`         |
| **`BinaryOperator<T>`** | `T apply(T t1, T t2)` | Combines two objects into one. Used in `reduce()`. | `(sum, i) -> sum + i`             |

---

### Method References

A shorthand for a lambda expression that calls a single method.

| Type             | Syntax                       | Lambda Equivalent                |
| :--------------- | :--------------------------- | :------------------------------- |
| **Static**       | `ClassName::staticMethod`    | `x -> ClassName.staticMethod(x)` |
| **Instance** (on a particular object) | `instance::instanceMethod` | `x -> instance.instanceMethod(x)` |
| **Instance** (on an arbitrary object) | `ClassName::instanceMethod`  | `(x, y) -> x.instanceMethod(y)`  |
| **Constructor**  | `ClassName::new`             | `() -> new ClassName()`          |

---

### `Optional` - Avoiding `NullPointerException`

`Optional` is a container that may or may not hold a non-null value.

**Creation**:
*   `Optional.of(value)` - For a non-null value.
*   `Optional.ofNullable(value)` - For a value that might be null.
*   `Optional.empty()` - For an absent value.

**Usage**:
*   `isPresent()` / `isEmpty()`: Check for presence.
*   `ifPresent(Consumer<T>)`: Execute code only if a value is present.
*   `map(Function<T, R>)`: Transform the value if present.
*   `filter(Predicate<T>)`: Keep the value only if it matches a condition.
*   `orElse(T other)`: Return the value if present, otherwise return a default value. **(default is always created)**
*   `orElseGet(Supplier<T>)`: Return the value if present, otherwise return a value from a supplier. **(supplier is only called if needed)**
*   `orElseThrow(Supplier<X>)`: Return the value if present, otherwise throw an exception.

**Anti-Patterns**: Avoid `Optional` in fields and method parameters. Avoid `.get()` without checking presence.

---

### Stream API Pipeline

A stream pipeline consists of a source, zero or more intermediate operations, and one terminal operation.

**`Source` -> `Intermediate Operation(s)` -> `Terminal Operation`**

**Key Intermediate Operations (Lazy)**
*   `filter(Predicate<T>)`: Selects elements.
*   `map(Function<T, R>)`: Transforms elements (one-to-one).
*   `flatMap(Function<T, Stream<R>>)`: Transforms and flattens (one-to-many).
*   `sorted()`: Sorts elements.
*   `distinct()`: Removes duplicates (uses `equals()`).
*   `peek(Consumer<T>)`: Performs a side-effect (useful for debugging).

**Key Terminal Operations (Eager)**
*   `forEach(Consumer<T>)`: Performs a side-effect for each element.
*   `collect(Collectors.toList() / toSet() / toMap())`: Gathers results into a collection.
*   `reduce()`: Combines all elements into a single result.
*   `anyMatch()`, `allMatch()`, `noneMatch()`: Returns `boolean`.
*   `findFirst()`, `findAny()`: Returns `Optional<T>`.
*   `count()`: Returns `long`.

**`Collectors` for `collect()`**
*   `toList()`, `toSet()`
*   `groupingBy(Function)`: Groups elements into a `Map`.
*   `partitioningBy(Predicate)`: Splits elements into a `Map<Boolean, List<T>>`.
*   `joining(CharSequence)`: Joins strings.
*   `summarizingInt()`, `averagingDouble()`, etc.: For statistical analysis.
