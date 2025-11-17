package com.learn.day07.queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {
        // --- LinkedList as a FIFO Queue ---
        System.out.println("--- LinkedList as a FIFO Queue ---");
        Queue<String> fifoQueue = new LinkedList<>();
        fifoQueue.offer("First");
        fifoQueue.offer("Second");
        fifoQueue.offer("Third");
        System.out.println("Queue state: " + fifoQueue);
        System.out.println("Polling: " + fifoQueue.poll()); // First
        System.out.println("Polling: " + fifoQueue.poll()); // Second
        System.out.println("Final queue state: " + fifoQueue);

        // --- ArrayDeque as a Stack (LIFO) ---
        System.out.println("\n--- ArrayDeque as a Stack (LIFO) ---");
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack state: " + stack);
        System.out.println("Peeking: " + stack.peek()); // C
        System.out.println("Popping: " + stack.pop());   // C
        System.out.println("Final stack state: " + stack);

        // --- PriorityQueue ---
        System.out.println("\n--- PriorityQueue (Natural Order) ---");
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(5);
        priorityQueue.offer(1);
        priorityQueue.offer(3);
        System.out.println("PriorityQueue state (internal order): " + priorityQueue);
        System.out.println("Polling: " + priorityQueue.poll()); // 1
        System.out.println("Polling: " + priorityQueue.poll()); // 3

        System.out.println("\n--- PriorityQueue (Custom Comparator) ---");
        Queue<Task> taskQueue = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority));
        taskQueue.offer(new Task("High priority task", 1));
        taskQueue.offer(new Task("Low priority task", 3));
        taskQueue.offer(new Task("Medium priority task", 2));
        System.out.println("Polling task: " + taskQueue.poll()); // High priority
        System.out.println("Polling task: " + taskQueue.poll()); // Medium priority
    }
}

class Task {
    private final String description;
    private final int priority;

    public Task(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Task{desc='" + description + "', priority=" + priority + "}";
    }
}
