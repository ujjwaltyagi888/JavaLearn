# Day 9: Concurrency - Quiz

Test your understanding of Java's concurrency features. Choose the best answer for each question.

---

**1. Which is the preferred way to create a task for a thread to run?**
a) `extends Thread`
b) `implements Runnable`
c) `extends Object`
d) `implements Serializable`

**2. A race condition occurs when:**
a) A thread runs faster than another.
b) Multiple threads access shared, mutable state concurrently without proper synchronization.
c) A thread enters the `BLOCKED` state.
d) `Thread.sleep()` is called.

**3. The `volatile` keyword guarantees:**
a) Atomicity
b) Mutual exclusion
c) Visibility
d) Both atomicity and visibility

**4. Is the operation `i++` on a shared integer `i` thread-safe?**
a) Yes, because it's a single line of code.
b) No, because it is not an atomic operation.
c) Yes, if `i` is declared `volatile`.
d) Only if it's inside a `try-catch` block.

**5. What is the primary benefit of using an `ExecutorService`?**
a) It guarantees that tasks will run in the order they are submitted.
b) It simplifies thread management and improves performance by reusing threads.
c) It makes all operations non-blocking.
d) It automatically handles `InterruptedException`.

**6. What is the main difference between `Runnable` and `Callable`?**
a) `Runnable` is an interface, `Callable` is a class.
b) `Runnable.run()` can return a value, while `Callable.call()` cannot.
c) `Callable.call()` can return a value and throw a checked exception, while `Runnable.run()` cannot.
d) `Runnable` is used for short tasks, `Callable` for long tasks.

**7. In the Executor Framework, what does a `Future` object represent?**
a) The thread pool itself.
b) A task that has yet to be submitted.
c) The result of an asynchronous computation.
d) A configuration object for a thread.

**8. Which of the following is NOT a valid thread state in Java?**
a) `NEW`
b) `RUNNING`
c) `RUNNABLE`
d) `BLOCKED`

**9. Why is `CompletableFuture` often preferred over `Future`?**
a) It is easier to spell.
b) It supports blocking operations more efficiently.
c) It allows for a compositional, non-blocking style of chaining asynchronous operations.
d) It is the only way to run tasks asynchronously.

**10. What is a `BlockingQueue` primarily used for?**
a) Storing elements in a sorted order.
b) Implementing a high-performance cache.
c) Implementing the producer-consumer pattern.
d) Fast random access to elements.

---
### Answers

1.  **b) `implements Runnable`**. This is more flexible as it allows your class to extend another class.
2.  **b) Multiple threads access shared, mutable state concurrently without proper synchronization**. This can lead to unpredictable results.
3.  **c) Visibility**. It ensures that changes to a variable are immediately visible to other threads. It does not guarantee atomicity.
4.  **b) No, because it is not an atomic operation**. It involves a read, a modify, and a write step.
5.  **b) It simplifies thread management and improves performance by reusing threads**. This avoids the cost of creating new threads for every task.
6.  **c) `Callable.call()` can return a value and throw a checked exception, while `Runnable.run()` cannot**. This makes `Callable` suitable for tasks that produce a result.
7.  **c) The result of an asynchronous computation**. You can call `.get()` on it to retrieve the result (which blocks).
8.  **b) `RUNNING`**. The official state is `RUNNABLE`, which covers both "ready to run" and "currently running."
9.  **c) It allows for a compositional, non-blocking style of chaining asynchronous operations**. This makes it much easier to build complex asynchronous workflows.
10. **c) Implementing the producer-consumer pattern**. Its blocking `put()` and `take()` methods are ideal for this.
