package com.learn.day09.cf;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class CompletableFutureDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // --- 1. Basic Async Task ---
        System.out.println("--- 1. Basic Async Task ---");
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Hello from CompletableFuture";
        });

        System.out.println("Main thread is not blocked...");
        System.out.println("Result: " + future.get()); // Blocks here to get the result

        // --- 2. Chaining with thenApply ---
        System.out.println("\n--- 2. Chaining with thenApply ---");
        CompletableFuture<Integer> lengthFuture = future.thenApply(s -> {
            System.out.println("thenApply executing on thread: " + Thread.currentThread().getName());
            return s.length();
        });
        System.out.println("Length: " + lengthFuture.get());

        // --- 3. Chaining with thenCompose ---
        System.out.println("\n--- 3. Chaining with thenCompose ---");
        CompletableFuture<String> composedFuture = findUser()
                .thenCompose(user -> fetchUserGreeting(user));
        System.out.println("Greeting: " + composedFuture.get());

        // --- 4. Handling Exceptions ---
        System.out.println("\n--- 4. Handling Exceptions ---");
        CompletableFuture<String> errorFuture = CompletableFuture.supplyAsync(() -> {
            if (true) { // Simulate an error
                throw new IllegalStateException("An error occurred");
            }
            return "Success";
        }).exceptionally(ex -> {
            System.err.println("Caught exception: " + ex.getMessage());
            return "Default Value"; // Fallback value
        });
        System.out.println("Result after exception: " + errorFuture.get());
    }

    private static CompletableFuture<String> findUser() {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Finding user...");
            try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { }
            return "Alice";
        });
    }

    private static CompletableFuture<String> fetchUserGreeting(String user) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Fetching greeting for " + user + "...");
            try { TimeUnit.SECONDS.sleep(1); } catch (InterruptedException e) { }
            return "Hello, " + user;
        });
    }
}
