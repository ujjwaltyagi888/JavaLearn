package com.learn.day08;

import com.learn.day08.functional.LambdaBasicsDemo;
import com.learn.day08.optional.OptionalDemo;
import com.learn.day08.streams.StreamBasicsDemo;
import com.learn.day08.streams.CollectorsDemo;

/**
 * Main entry point to run all Day 8 demos.
 *
 * Compile from Day08-Functional-Streams/src:
 *   javac com/learn/day08/functional/*.java com/learn/day08/optional/*.java com/learn/day08/streams/*.java com/learn/day08/Main.java
 * Run:
 *   java com.learn.day08.Main
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Running All Day 8 Demos ---");

        System.out.println("\n\n--- Running LambdaBasicsDemo ---");
        LambdaBasicsDemo.main(args);

        System.out.println("\n\n--- Running OptionalDemo ---");
        OptionalDemo.main(args);

        System.out.println("\n\n--- Running StreamBasicsDemo ---");
        StreamBasicsDemo.main(args);

        System.out.println("\n\n--- Running CollectorsDemo ---");
        CollectorsDemo.main(args);

        System.out.println("\n--- All Demos Complete ---");
    }
}
