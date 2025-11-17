# Day 9: Concurrency - Cheatsheet

A one-page summary of core Java concurrency concepts.

---

### Threading Basics

*   **Creating Threads**:
    *   `implements Runnable`: **Preferred**. Separates task from `Thread`.
    *   `extends Thread`: Less flexible.
*   **Thread Lifecycle**: `NEW` -> `RUNNABLE` -> (`BLOCKED` | `WAITING` | `TIMED_WAITING`) -> `TERMINATED`.
*   **Race Condition**: Multiple threads access shared mutable data concurrently, leading to unpredictable results.

---

### Synchronization & Memory Model

| Keyword/Concept       | Guarantees                               | Use Case                                                              |
| :-------------------- | :--------------------------------------- | :-------------------------------------------------------------------- |
| **`synchronized`**    | **Atomicity** & **Visibility**           | Protecting compound actions (e.g., `i++`, check-then-act).            |
| **`volatile`**        | **Visibility** only                      | Simple flags or status indicators (e.g., `volatile boolean stop`).    |
| **`AtomicInteger`**   | **Atomicity** & **Visibility** (for one var) | Lock-free, thread-safe single-variable operations (e.g., counters).   |

*   **`i++` is NOT atomic**. It is a read-modify-write operation.
*   **Intrinsic Lock (Monitor)**: Every Java object has one. `synchronized` acquires this lock.

---

### Executor Framework (`java.util.concurrent`)

**Prefer Executors over manual thread creation.**

*   **`ExecutorService`**: Manages a pool of threads to execute tasks.
*   **Creating Pools**:
    *   `Executors.newFixedThreadPool(n)`: Bounded pool. Good for CPU-bound tasks.
    *   `Executors.newCachedThreadPool()`: Unbounded pool. Good for many short-lived tasks.
*   **Submitting Tasks**:
    *   `execute(Runnable)`: Fire-and-forget.
    *   `submit(Callable<V>)`: Returns a `Future<V>` to get the result.
*   **Shutdown**:
    *   `shutdown()`: Graceful shutdown (waits for tasks to finish).
    *   `shutdownNow()`: Abrupt shutdown (attempts to interrupt running tasks).
    *   **Always shut down your executors.**

---

### `Future` vs. `CompletableFuture`

*   **`Future<V>`**: Represents a future result. `get()` is **blocking**. Composition is difficult.
*   **`CompletableFuture<V>`**: Modern, non-blocking, and compositional.
    *   **Creation**: `supplyAsync(Supplier<V>)`, `runAsync(Runnable)`.
    *   **Composition**:
        *   `thenApply(Function)`: Transform the result. (Sync)
        *   `thenCompose(Function)`: Chain another async operation. (Async)
        *   `thenAccept(Consumer)`: Consume the result. (Sync)
    *   **Error Handling**: `exceptionally()`, `handle()`.
    *   **Combining**: `allOf()`, `anyOf()`.

---

### High-Level Concurrency Utilities

*   **`ConcurrentHashMap`**: The standard thread-safe `Map`. Far superior to a synchronized `HashMap`.
*   **`BlockingQueue<E>`**: A thread-safe queue for producer-consumer patterns.
    *   `put(E)`: Blocks if full.
    *   `take()`: Blocks if empty.
*   **`CountDownLatch`**: A one-time barrier. Allows one or more threads to wait until a set of operations being performed in other threads completes.
*   **`Semaphore`**: A counting semaphore. Controls access to a shared resource through the use of a counter.

---

### Concurrency Problems & Solutions

*   **Race Condition**: Uncontrolled access to shared mutable state.
    *   **Solution**: `synchronized`, locks, or atomic variables.
*   **Deadlock**: Two or more threads are blocked forever, each waiting for a resource held by the other.
    *   **Solution**: Lock ordering (always acquire locks in the same global order), `tryLock` with timeouts.
*   **Livelock**: Threads are active but unable to make progress (e.g., repeatedly trying and failing to acquire locks).
*   **Starvation**: A thread is perpetually denied access to a resource it needs to make progress.
