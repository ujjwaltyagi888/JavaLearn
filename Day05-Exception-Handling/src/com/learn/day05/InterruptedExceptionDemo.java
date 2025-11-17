package com.learn.day05;

/**
 * Demonstrates how to correctly handle InterruptedException.
 *
 * Compile (from Day05-Exception-Handling/src):
 *   javac com/learn/day05/InterruptedExceptionDemo.java
 * Run (from Main.java):
 *   This demo is called from Main.java
 */
public class InterruptedExceptionDemo {

    public static void main(String[] args) {
        System.out.println("--- InterruptedException Demo ---");
        System.out.println("Starting a task that will be interrupted...");
        
        Thread taskThread = new Thread(new InterruptibleTask());
        taskThread.start();
        
        try {
            // Let the task run for a bit
            Thread.sleep(500);
            
            // Interrupt the task thread
            System.out.println("Main thread: interrupting the task thread.");
            taskThread.interrupt();
            
            // Wait for the task thread to finish
            taskThread.join();
        } catch (InterruptedException e) {
            // Main thread itself was interrupted, restore flag
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Main thread: task thread has finished.");
    }
}

class InterruptibleTask implements Runnable {
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                System.out.println("Task thread: working... then sleeping for 1s.");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // Caught the interrupt signal
                System.out.println("Task thread: caught InterruptedException!");
                
                // BEST PRACTICE: Restore the interrupted status
                Thread.currentThread().interrupt();
                
                // Clean up and exit the loop/method
                System.out.println("Task thread: Restored interrupt status. Exiting.");
                break; // Exit the loop
            }
        }
        System.out.println("Task thread: loop finished.");
    }
}
