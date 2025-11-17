package com.learn.day09.threads;

public class ThreadBasicsDemo {

    public static void main(String[] args) throws InterruptedException {
        // --- 1. Creating threads ---
        System.out.println("--- 1. Creating Threads ---");

        // Method 1: Extending Thread
        MyThread myThread = new MyThread();
        myThread.start();

        // Method 2: Implementing Runnable (Preferred)
        Thread runnableThread = new Thread(new MyRunnable());
        runnableThread.start();

        // --- 2. Thread.sleep() and join() ---
        System.out.println("\n--- 2. Thread Sleep and Join ---");
        System.out.println("Main thread waiting for other threads to finish...");
        myThread.join();
        runnableThread.join();
        System.out.println("All threads have finished execution.");

        // --- 3. Daemon Threads ---
        System.out.println("\n--- 3. Daemon Threads ---");
        Thread daemonThread = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("Daemon thread is running...");
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        daemonThread.setDaemon(true); // Mark this as a daemon thread
        daemonThread.start();

        System.out.println("Main thread is finishing. Daemon thread will be terminated automatically.");
    }
}

// Method 1: Extending Thread
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Executing thread by extending Thread class.");
    }
}

// Method 2: Implementing Runnable
class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Executing thread by implementing Runnable interface.");
    }
}
