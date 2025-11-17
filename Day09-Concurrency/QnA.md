# Day 9: Concurrency - Q&A

This section contains common interview questions about Java's concurrency and multithreading features.

---

### Threading Fundamentals

**Q1: What's the difference between a process and a thread?**

**A:**
*   A **process** is an instance of a program running in its own memory space. Processes are heavyweight and isolated from each other.
*   A **thread** is the smallest unit of execution within a process. Multiple threads can exist within a single process and share the same memory space (heap), making communication between them easier but also creating the risk of concurrency issues.

**Q2: What are the two main ways to create a thread in Java? Which is preferred?**

**A:**
1.  **`extends Thread`**: You create a class that inherits from `java.lang.Thread` and overrides its `run()` method.
2.  **`implements Runnable`**: You create a class that implements the `java.lang.Runnable` interface and provides an implementation for its `run()` method. You then pass an instance of this class to a `Thread`'s constructor.

**Implementing `Runnable` is preferred** because it is more flexible. Java does not support multiple inheritance, so extending `Thread` prevents your class from extending any other class. Implementing `Runnable` separates the task from the execution mechanism.

**Q3: What is a race condition?**

**A:** A race condition occurs when two or more threads access and manipulate shared data concurrently, and the final outcome depends on the particular order in which the operations are executed. A classic example is a shared counter being incremented by multiple threads without synchronization, which can lead to lost updates.

---

### Synchronization and Memory Model

**Q4: What does the `synchronized` keyword do?**

**A:** The `synchronized` keyword provides a locking mechanism to enforce mutual exclusion. When a thread enters a `synchronized` method or block, it acquires the intrinsic lock (monitor) for that object, and no other thread can enter a `synchronized` block on the same object until the lock is released. It guarantees both **mutual exclusion** and **visibility** of memory writes.

**Q5: What is the difference between `synchronized` and `volatile`?**

**A:**
*   **`synchronized`**: Guarantees both **mutual exclusion** (only one thread can execute a critical section at a time) and **visibility** (changes made by one thread are visible to others).
*   **`volatile`**: Only guarantees **visibility**. It ensures that reads and writes to a `volatile` variable are made directly to and from main memory, not a thread's local cache. It does **not** provide atomicity for compound operations like `i++`.

You would use `volatile` for simple flags or status indicators that are changed by one thread and read by others, but for any operation that requires a read-modify-write sequence (like a counter), you must use `synchronized` or an atomic variable.

**Q6: Is `i++` an atomic operation?**

**A:** No, it is not. It consists of three separate operations: reading the current value of `i`, incrementing that value, and writing the new value back. Without synchronization, another thread could read the same initial value before the first thread has written its update, leading to a lost update.

---

### Executor Framework and `CompletableFuture`

**Q7: Why should you prefer using an `ExecutorService` over manually creating threads?**

**A:** The `ExecutorService` abstracts away thread management. It provides several benefits:
*   **Performance**: Reusing existing threads from a thread pool avoids the overhead of creating a new thread for every task.
*   **Resource Management**: It allows you to control the number of active threads, preventing you from overwhelming the system with too many threads.
*   **Flexibility**: It provides a more powerful API for managing task lifecycles, including retrieving results (`Future`) and shutting down gracefully.

**Q8: What is the difference between `Callable` and `Runnable`?**

**A:**
*   **`Runnable`**: Its `run()` method is `void` and cannot throw a checked exception.
*   **`Callable`**: Its `call()` method returns a value (via a `Future`) and can throw a checked exception.

**Q9: What is a `Future`? What are its limitations?**

**A:** A `Future` represents the result of an asynchronous computation. You can use it to check if the computation is complete, wait for its completion, and retrieve the result. Its main limitation is that its `get()` method is **blocking**. It's also difficult to compose multiple `Future`s together in a non-blocking way.

**Q10: How does `CompletableFuture` improve upon `Future`?**

**A:** `CompletableFuture` is a more powerful and flexible implementation of `Future`. It supports a compositional and non-blocking style of asynchronous programming. You can chain operations together using methods like `thenApply()`, `thenCompose()`, and `thenAccept()`, and handle errors with `exceptionally()`. It allows you to build complex asynchronous pipelines without blocking.
