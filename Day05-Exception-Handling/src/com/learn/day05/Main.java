package com.learn.day05;

/**
 * Main entry point to run all Day 5 demos.
 *
 * Compile from Day05-Exception-Handling/src:
 *   javac com/learn/day05/*.java
 * Run:
 *   java com.learn.day05.Main
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Running All Day 5 Demos ---");

        System.out.println("\n\n--- Running ExceptionBasicsDemo ---");
        ExceptionBasicsDemo.main(args);

        System.out.println("\n\n--- Running TryWithResourcesDemo ---");
        TryWithResourcesDemo.main(args);
        
        System.out.println("\n\n--- Running CustomExceptionsDemo ---");
        CustomExceptionsDemo.main(args);

        System.out.println("\n\n--- Running ExceptionMappingDemo ---");
        ExceptionMappingDemo.main(args);

        System.out.println("\n\n--- Running FinallyReturnPitfallDemo ---");
        FinallyReturnPitfallDemo.main(args);

        System.out.println("\n\n--- Running InterruptedExceptionDemo ---");
        // This demo will run for a short time and be interrupted.
        Thread interruptDemoThread = new Thread(() -> InterruptedExceptionDemo.main(args));
        interruptDemoThread.start();
        Thread.sleep(500); // Let it run for a bit
        interruptDemoThread.interrupt(); // Interrupt it
        interruptDemoThread.join(); // Wait for it to finish

        System.out.println("\n--- All Demos Complete ---");
    }
}
