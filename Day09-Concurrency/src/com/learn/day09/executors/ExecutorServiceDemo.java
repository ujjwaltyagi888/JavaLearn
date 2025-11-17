package com.learn.day09.executors;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceDemo {

    public static void main(String[] args) {
        // Create a fixed-size thread pool
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // --- 1. Submitting a Runnable (fire-and-forget) ---
        System.out.println("--- 1. Submitting a Runnable ---");
        executor.submit(() -> {
            System.out.println("Runnable task running on thread: " + Thread.currentThread().getName());
        });

        // --- 2. Submitting a Callable and getting a result with Future ---
        System.out.println("\n--- 2. Submitting a Callable ---");
        Callable<String> callableTask = () -> {
            System.out.println("Callable task running on thread: " + Thread.currentThread().getName());
            TimeUnit.SECONDS.sleep(2); // Simulate work
            return "Callable task result";
        };

        Future<String> future = executor.submit(callableTask);
        System.out.println("Main thread: Task submitted, doing other work...");

        try {
            // This blocks until the result is available
            String result = future.get();
            System.out.println("Main thread: Got result from Future: '" + result + "'");
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        // --- 3. Shutting down the executor ---
        System.out.println("\n--- 3. Shutting down the executor ---");
        executor.shutdown(); // Initiates a graceful shutdown
        try {
            // Wait for currently executing tasks to finish
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                System.err.println("Executor did not terminate in the specified time.");
                executor.shutdownNow(); // Force shutdown
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        System.out.println("Executor has been shut down.");
    }
}
