package com.learn.day08.optional;

import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {
        // --- Creating Optionals ---
        Optional<String> present = findUserById("123");
        Optional<String> absent = findUserById("456");

        // --- Bad Practice: .get() without .isPresent() ---
        // absent.get(); // This would throw a NoSuchElementException

        // --- Good Practices ---
        System.out.println("--- Optional Best Practices ---");

        // 1. orElse: Provide a default value
        String user1 = present.orElse("Guest");
        System.out.println("User 1: " + user1); // Alice

        String user2 = absent.orElse("Guest");
        System.out.println("User 2: " + user2); // Guest

        // 2. orElseGet: Provide a default value via a Supplier (called only if needed)
        String user3 = absent.orElseGet(() -> {
            System.out.println("(Computing default value...)");
            return "DefaultUser";
        });
        System.out.println("User 3: " + user3);

        // 3. orElseThrow: Throw an exception if absent
        try {
            String user4 = absent.orElseThrow(() -> new IllegalStateException("User not found"));
        } catch (IllegalStateException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        // 4. ifPresent: Perform an action only if a value is present
        present.ifPresent(name -> System.out.println("Welcome, " + name));

        // 5. map: Transform the value inside the Optional
        Optional<Integer> length = present.map(String::length);
        length.ifPresent(len -> System.out.println("User name length: " + len));
    }

    // A method that returns an Optional instead of null
    public static Optional<String> findUserById(String id) {
        if ("123".equals(id)) {
            return Optional.of("Alice");
        } else {
            return Optional.empty();
        }
    }
}
