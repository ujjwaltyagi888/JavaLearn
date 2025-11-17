package com.learn.day01.solutions;

// 1. Create a dummy resource class
class Resource implements AutoCloseable {
    private final String name;

    public Resource(String name) {
        this.name = name;
        System.out.println("Resource '" + name + "' created.");
    }

    public void use() {
        System.out.println("Using resource '" + name + "'.");
        // Simulate a potential error
        if ("fail".equals(name)) {
            throw new RuntimeException("Error while using resource.");
        }
    }

    @Override
    public void close() {
        System.out.println("Resource '" + name + "' closed.");
    }
}

public class Exercise5_Solution {

    public static void main(String[] args) {
        System.out.println("--- 1. Demonstrating try-finally block ---");
        useResourceWithFinally("classic");
        
        System.out.println("\n--- Now with an exception ---");
        try {
            useResourceWithFinally("fail");
        } catch (Exception e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        System.out.println("\n\n--- 2. Demonstrating try-with-resources block ---");
        useResourceWithTWR("modern");
        
        System.out.println("\n--- Now with an exception ---");
        try {
            useResourceWithTWR("fail");
        } catch (Exception e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }

    // 2. Traditional try-finally
    public static void useResourceWithFinally(String name) {
        Resource res = new Resource(name);
        try {
            res.use();
        } finally {
            // Cleanup must happen here
            res.close();
        }
    }

    // 3. Modern try-with-resources
    public static void useResourceWithTWR(String name) {
        // Resource is declared in the try statement
        try (Resource res = new Resource(name)) {
            res.use();
        } // res.close() is automatically called here
    }
}
