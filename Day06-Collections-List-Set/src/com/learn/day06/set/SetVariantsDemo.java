package com.learn.day06.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetVariantsDemo {

    public static void main(String[] args) {
        // --- HashSet: No order ---
        System.out.println("--- HashSet (No Order) ---");
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Charlie");
        hashSet.add("Alice");
        hashSet.add("Eve");
        hashSet.add("Bob");
        hashSet.add("Alice"); // Duplicate is ignored
        System.out.println("HashSet elements: " + hashSet);

        // --- LinkedHashSet: Insertion order ---
        System.out.println("\n--- LinkedHashSet (Insertion Order) ---");
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Charlie");
        linkedHashSet.add("Alice");
        linkedHashSet.add("Eve");
        linkedHashSet.add("Bob");
        System.out.println("LinkedHashSet elements: " + linkedHashSet);

        // --- TreeSet: Sorted order ---
        System.out.println("\n--- TreeSet (Sorted Order) ---");
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Charlie");
        treeSet.add("Alice");
        treeSet.add("Eve");
        treeSet.add("Bob");
        System.out.println("TreeSet elements: " + treeSet);
    }
}
