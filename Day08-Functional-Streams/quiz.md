# Day 8: Functional Programming - Quiz

Test your understanding of Java's functional programming features. Choose the best answer for each question.

---

**1. Which of the following is a valid lambda expression for a `Predicate<String>`?**
a) `s -> s.length()`
b) `(s) -> s.isEmpty()`
c) `s -> System.out.println(s)`
d) `() -> "Hello"`

**2. A functional interface must contain:**
a) At least one abstract method.
b) Exactly one abstract method.
c) No abstract methods.
d) Only `static` methods.

**3. Which method reference is equivalent to the lambda `s -> s.toUpperCase()`?**
a) `s::toUpperCase`
b) `String::toUpperCase`
c) `toUpperCase()`
d) `Object::toUpperCase`

**4. What is the key difference between `Optional.orElse()` and `Optional.orElseGet()`?**
a) `orElseGet()` is only available for `String` types.
b) `orElse()` always creates the default object, while `orElseGet()` only creates it if the `Optional` is empty.
c) `orElse()` can return `null`, while `orElseGet()` cannot.
d) There is no difference.

**5. What is a major risk of using a parallel stream?**
a) It is always slower than a sequential stream.
b) It can only be used with `List`s.
c) It can lead to data races and incorrect results if used with stateful lambdas or shared mutable state.
d) It throws a `ConcurrentModificationException` if the source collection is modified.

**6. Which of the following is a terminal operation in the Stream API?**
a) `map()`
b) `filter()`
c) `collect()`
d) `sorted()`

**7. You have a `List<List<String>>`. Which stream operation would be best to get a `Stream<String>` containing all the strings from all the inner lists?**
a) `map()`
b) `flatMap()`
c) `reduce()`
d) `collect()`

**8. What does a "lazy" operation in the Stream API mean?**
a) It is an operation that is slow to execute.
b) It is an operation that is not executed until a terminal operation is invoked.
c) It is an operation that can only be used on `LinkedLists`.
d) It is an operation that runs in a separate thread.

**9. Which functional interface would you use for a lambda that takes two `Integers` and returns their sum?**
a) `Function<Integer, Integer>`
b) `Predicate<Integer>`
c) `BinaryOperator<Integer>`
d) `Supplier<Integer>`

**10. What is the best way to get a value from an `Optional` if you want to throw a specific exception when the value is absent?**
a) Use `.get()` inside a `try-catch` block.
b) Use `.isPresent()` followed by `.get()`.
c) Use `.orElseThrow(() -> new MyCustomException())`.
d) Use `.orElse(null)`.

---
### Answers

1.  **b) `(s) -> s.isEmpty()`**. A `Predicate` takes one argument and returns a `boolean`.
2.  **b) Exactly one abstract method**. This is the definition of a functional interface.
3.  **b) `String::toUpperCase`**. This is a reference to an instance method on an arbitrary object of type `String`.
4.  **b) `orElse()` always creates the default object, while `orElseGet()` only creates it if the `Optional` is empty**. This makes `orElseGet` more performant if the default object is expensive to create.
5.  **c) It can lead to data races and incorrect results if used with stateful lambdas or shared mutable state**. Parallelism requires statelessness and thread-safety.
6.  **c) `collect()`**. `map`, `filter`, and `sorted` are intermediate operations.
7.  **b) `flatMap()`**. `flatMap` is designed to transform one element into a stream of zero or more elements and then flatten those streams into a single stream.
8.  **b) It is an operation that is not executed until a terminal operation is invoked**. This allows the Stream API to perform optimizations.
9.  **c) `BinaryOperator<Integer>`**. This takes two arguments of the same type and returns a result of that same type.
10. **c) Use `.orElseThrow(() -> new MyCustomException())`**. This is the most idiomatic and concise way to handle the "absent" case by throwing an exception.
