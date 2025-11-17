package com.learn.day06.list;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayListVsLinkedListDemo {

    public static void main(String[] args) {
        int numElements = 100_000;

        // --- Add to beginning ---
        System.out.println("--- Testing Add to Beginning ---");
        List<Integer> arrayList = new ArrayList<>();
        long startTime = System.nanoTime();
        addToBeginning(arrayList, numElements);
        long endTime = System.nanoTime();
        System.out.printf("ArrayList took: %,d ms%n", (endTime - startTime) / 1_000_000);

        List<Integer> linkedList = new LinkedList<>();
        startTime = System.nanoTime();
        addToBeginning(linkedList, numElements);
        endTime = System.nanoTime();
        System.out.printf("LinkedList took: %,d ms%n", (endTime - startTime) / 1_000_000);
        System.out.println("Why? LinkedList just updates pointers (O(1)), while ArrayList shifts the entire array (O(n)) for each add at the start.");

        // --- Random Access ---
        System.out.println("\n--- Testing Random Access ---");
        // We reuse the lists created above
        startTime = System.nanoTime();
        randomAccess(arrayList, numElements);
        endTime = System.nanoTime();
        System.out.printf("ArrayList took: %,d ms%n", (endTime - startTime) / 1_000_000);

        startTime = System.nanoTime();
        randomAccess(linkedList, numElements);
        endTime = System.nanoTime();
        System.out.printf("LinkedList took: %,d ms%n", (endTime - startTime) / 1_000_000);
        System.out.println("Why? ArrayList is a direct memory lookup (O(1)), while LinkedList must traverse the list (O(n)).");
    }

    private static void addToBeginning(List<Integer> list, int numElements) {
        for (int i = 0; i < numElements; i++) {
            list.add(0, i);
        }
    }

    private static void randomAccess(List<Integer> list, int numElements) {
        for (int i = 0; i < numElements; i++) {
            list.get(i);
        }
    }
}
