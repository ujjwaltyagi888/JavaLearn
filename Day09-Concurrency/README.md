# Day 9: Concurrency and Multithreading

This section covers the fundamentals of concurrency in Java, including the thread lifecycle, synchronization mechanisms, the Executor Framework, and modern asynchronous programming with `CompletableFuture`.

---

### 1. Threading Fundamentals

*   **Thread Lifecycle**: A Java thread can be in one of these states:
    *   `NEW`: The thread has been created but not yet started.
    *   `RUNNABLE`: The thread is eligible to be run by the scheduler. This includes both the "running" and "ready to run" states.
    *   `BLOCKED`: The thread is waiting to acquire a monitor lock (e.g., to enter a `synchronized` block).
    *   `WAITING`: The thread is waiting indefinitely for another thread to perform a particular action (e.g., by calling `Object.wait()` or `Thread.join()`).
    *   `TIMED_WAITING`: The thread is waiting for a specified amount of time (e.g., by calling `Thread.sleep()`).
    *   `TERMINATED`: The thread has completed its execution.

*   **Creating Threads**:
    *   **`extends Thread`**: Simple, but less flexible as Java does not support multiple inheritance.
    *   **`implements Runnable`**: **Preferred**. More flexible, as you can implement multiple interfaces. It separates the task (`Runnable`) from the execution mechanism (`Thread`).

*   **Race Conditions**: Occur when multiple threads access and manipulate shared, mutable state concurrently, leading to unpredictable results.

---

### 2. Synchronization and the Java Memory Model

*   **`synchronized`**: A keyword that provides a locking mechanism to ensure that only one thread can execute a block of code at a time. It can be applied to methods or blocks of code.
    *   When a thread enters a `synchronized` block, it acquires the **intrinsic lock** (or "monitor") for that object. Other threads are blocked until the lock is released.
    *   `synchronized` guarantees both **mutual exclusion** (only one thread at a time) and **visibility** (changes made by one thread are visible to others when they acquire the same lock).

*   **`volatile`**: A keyword that guarantees **visibility** but **not atomicity**.
    *   It ensures that reads and writes to a `volatile` variable are always made to and from main memory, not from a thread's local cache.
    *   It is **not** sufficient for compound actions like incrementing a counter (`i++`), as that is a read-modify-write operation which is not atomic. For that, you need `synchronized` or an `AtomicInteger`.

*   **`java.util.concurrent.atomic`**: Provides classes like `AtomicInteger` and `AtomicLong` that support lock-free, thread-safe programming on single variables using **Compare-And-Swap (CAS)** operations.

---

### 3. The Executor Framework

Manually creating and managing threads is error-prone. The Executor Framework abstracts away thread management and provides a better way to manage concurrent tasks.

*   **`ExecutorService`**: An interface for running asynchronous tasks.
*   **Thread Pools**: A collection of worker threads that can be used to execute tasks. This avoids the overhead of creating a new thread for every task.
    *   **`newFixedThreadPool(int n)`**: A pool with a fixed number of threads. Good for CPU-intensive tasks.
    *   **`newCachedThreadPool()`**: An unbounded pool that creates new threads as needed but will reuse previously constructed threads when they are available.
*   **`Callable<V>` vs. `Runnable`**:
    *   `Runnable`: Its `run()` method returns `void`.
    *   `Callable<V>`: Its `call()` method returns a value of type `V` and can throw a checked exception.
*   **`Future<V>`**: Represents the result of an asynchronous computation. It provides a `get()` method to retrieve the result (which blocks until the computation is complete) and a `cancel()` method.

---

### 4. `CompletableFuture` (Java 8+)

A more powerful and flexible evolution of `Future` that supports a compositional, non-blocking style of asynchronous programming.

*   **Creating**:
    *   `supplyAsync(Supplier<U>)`: Runs a task asynchronously and returns a `CompletableFuture` with the result.
    *   `runAsync(Runnable)`: Runs a task asynchronously with no return value.
*   **Composing**:
    *   **`thenApply(Function<T, R>)`**: Transforms the result when it's available.
    *   **`thenCompose(Function<T, CompletionStage<R>>)`**: Chains another asynchronous computation. Use this when the next action also returns a `CompletableFuture`.
    *   **`thenAccept(Consumer<T>)`**: Consumes the result when it's available.
    *   **`allOf(CompletableFuture<?>... cfs)`**: Returns a `CompletableFuture` that completes when all of the given `CompletableFuture`s complete.

---

### 5. Producer-Consumer Pattern with `BlockingQueue`

*   A classic concurrency pattern where "producer" threads create work and "consumer" threads process it.
*   **`BlockingQueue`**: A thread-safe queue that handles the synchronization.
    *   `put(E e)`: Blocks if the queue is full.
    *   `take()`: Blocks if the queue is empty.
*   This pattern decouples the producers from the consumers and naturally handles backpressure (producers will block if consumers can't keep up).
