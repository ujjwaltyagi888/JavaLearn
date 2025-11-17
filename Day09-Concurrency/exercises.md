# Day 9: Concurrency - Exercises

These exercises will provide hands-on practice with Java's concurrency features.

---

### Exercise 1: Race Condition

**Task**: Create a simple counter and show how a race condition occurs. Then, fix it using `synchronized`.

1.  Create a class `Counter` with a method `increment()` that increases a public `int` field.
2.  In `main`, create an `ExecutorService` with a fixed thread pool (e.g., 4 threads).
3.  Submit a task (e.g., 1000 times) that calls the `increment()` method on a single `Counter` instance.
4.  After all tasks are submitted, shut down the executor and wait for completion.
5.  Print the final value of the counter. Observe that it is almost certainly **less than 1000**.
6.  **Fix**: Add the `synchronized` keyword to the `increment()` method and re-run. Observe that the final count is now correct.

**Goal**: Physically see a race condition in action and understand how `synchronized` prevents it.

---

### Exercise 2: `volatile` vs. `AtomicInteger`

**Task**: Demonstrate that `volatile` does not guarantee atomicity.

1.  Repeat the `Counter` exercise from above, but this time, make the counter field `volatile` and remove the `synchronized` keyword.
2.  Run the test again. Observe that the result is still incorrect. Explain why `volatile` is not enough.
3.  **Fix**: Replace the `volatile int` with an `java.util.concurrent.atomic.AtomicInteger` and use its `incrementAndGet()` method. Re-run and observe that the result is now correct without needing `synchronized`.

**Goal**: Understand the difference between visibility (`volatile`) and atomicity (`AtomicInteger`, `synchronized`).

---

### Exercise 3: `ExecutorService` and `Callable`

**Task**: Use an `ExecutorService` to run a task that returns a value.

1.  Create a class that implements `Callable<String>`. Its `call()` method should simulate a long-running task (e.g., with `Thread.sleep()`) and return a string result.
2.  In `main`, create an `ExecutorService`.
3.  Submit your `Callable` task to the executor, which will return a `Future<String>`.
4.  While the task is running, print a message from the main thread (e.g., "Main thread is doing other work...").
5.  Call `future.get()` to retrieve the result. Observe that this call blocks until the task is complete.
6.  Print the result and shut down the executor.

**Goal**: Practice using `Callable` and `Future` for asynchronous tasks that produce a result.

---

### Exercise 4: Producer-Consumer with `BlockingQueue`

**Task**: Implement a simple producer-consumer pattern.

1.  Create a `BlockingQueue<Integer>` (e.g., an `ArrayBlockingQueue` with a small capacity like 10).
2.  Create a `Producer` `Runnable` that adds numbers to the queue in a loop. Include a `Thread.sleep()` to simulate work.
3.  Create a `Consumer` `Runnable` that takes numbers from the queue in a loop and processes them (e.g., prints them).
4.  In `main`, start one producer thread and one consumer thread.
5.  Let them run for a while and then interrupt them to stop the program.

**Goal**: Understand how a `BlockingQueue` can be used to safely pass data between threads.

---

### Exercise 5: `CompletableFuture`

**Task**: Chain two asynchronous tasks using `CompletableFuture`.

1.  Create two methods:
    *   `CompletableFuture<String> findUser()`: Simulates fetching a user name asynchronously. Use `supplyAsync` and a `Thread.sleep()`.
    *   `CompletableFuture<String> fetchUserGreeting(String user)`: Simulates fetching a personalized greeting for a user.
2.  In `main`, use `thenCompose()` to chain these two operations. The result of the first `CompletableFuture` should be the input to the second.
3.  Use `thenAccept()` to print the final greeting once it is available.
4.  Use `.join()` at the end to ensure the main thread waits for the asynchronous pipeline to complete before exiting.

**Goal**: Learn the basics of creating and composing non-blocking asynchronous workflows with `CompletableFuture`.
