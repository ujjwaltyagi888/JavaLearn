package com.learn.day07;

import com.learn.day07.map.MapVariantsDemo;
import com.learn.day07.queue.QueueDemo;

/**
 * Main entry point to run all Day 7 demos.
 *
 * Compile from Day07-Collections-Map-Queue/src:
 *   javac com/learn/day07/map/*.java com/learn/day07/queue/*.java com/learn/day07/Main.java
 * Run:
 *   java com.learn.day07.Main
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Running All Day 7 Demos ---");

        System.out.println("\n\n--- Running MapVariantsDemo ---");
        MapVariantsDemo.main(args);

        System.out.println("\n\n--- Running QueueDemo ---");
        QueueDemo.main(args);

        System.out.println("\n--- All Demos Complete ---");
    }
}
