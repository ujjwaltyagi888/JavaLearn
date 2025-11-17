package com.learn.day02;

import com.learn.day02.person.Person;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- Day 2: Data Types, Strings, and Wrappers Demos ---");

        demonstrateIntegerCaching();
        demonstrateAutoboxingNPE();
        demonstrateStringConcatenation();
        demonstratePersonClass();

        System.out.println("\n--- Demos Complete ---");
    }

    private static void demonstrateIntegerCaching() {
        System.out.println("\n1. Demonstrating Integer Caching:");
        Integer a = 127;
        Integer b = 127;
        System.out.println("Integer a = 127, b = 127 | a == b: " + (a == b)); // true (cached)

        Integer c = 128;
        Integer d = 128;
        System.out.println("Integer c = 128, d = 128 | c == d: " + (c == d)); // false (not cached)
        System.out.println("Integer c = 128, d = 128 | c.equals(d): " + c.equals(d)); // true
    }

    private static void demonstrateAutoboxingNPE() {
        System.out.println("\n2. Demonstrating Autoboxing NullPointerException:");
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, null, 40));

        try {
            int sum = sumList(numbers);
            System.out.println("Sum: " + sum);
        } catch (NullPointerException e) {
            System.out.println("Caught expected exception: " + e);
        }

        int safeSum = sumListSafely(numbers);
        System.out.println("Safely calculated sum: " + safeSum);
    }

    private static int sumList(List<Integer> list) {
        int total = 0;
        for (Integer i : list) {
            total += i; // Unboxing here: i.intValue(). Throws NPE if i is null.
        }
        return total;
    }

    private static int sumListSafely(List<Integer> list) {
        int total = 0;
        for (Integer i : list) {
            if (i != null) {
                total += i;
            }
        }
        return total;
    }

    private static void demonstrateStringConcatenation() {
        System.out.println("\n3. Demonstrating String Concatenation Performance:");
        int iterations = 50000;

        long startTime = System.nanoTime();
        inefficientConcat(iterations);
        long endTime = System.nanoTime();
        System.out.println("Time with '+' operator: " + (endTime - startTime) / 1_000_000 + " ms");

        startTime = System.nanoTime();
        efficientConcat(iterations);
        endTime = System.nanoTime();
        System.out.println("Time with StringBuilder: " + (endTime - startTime) / 1_000_000 + " ms");
    }

    private static String inefficientConcat(int iterations) {
        String result = "";
        for (int i = 0; i < iterations; i++) {
            result += "a";
        }
        return result;
    }

    private static String efficientConcat(int iterations) {
        StringBuilder sb = new StringBuilder(iterations);
        for (int i = 0; i < iterations; i++) {
            sb.append("a");
        }
        return sb.toString();
    }

    private static void demonstratePersonClass() {
        System.out.println("\n4. Demonstrating Person class with equals() and hashCode():");
        Person p1 = new Person("John", "Doe", 30);
        Person p2 = new Person("John", "Doe", 30);

        System.out.println("p1.toString(): " + p1);
        System.out.println("p1.equals(p2): " + p1.equals(p2));

        HashSet<Person> personSet = new HashSet<>();
        personSet.add(p1);

        System.out.println("Set contains p2? " + personSet.contains(p2));
    }
}
