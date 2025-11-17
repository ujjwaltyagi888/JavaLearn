package com.learn.day07.map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapVariantsDemo {

    public static void main(String[] args) {
        // --- HashMap: No order ---
        System.out.println("--- HashMap (No Order) ---");
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(4, "David");
        hashMap.put(1, "Alice");
        hashMap.put(3, "Charlie");
        hashMap.put(2, "Bob");
        System.out.println("HashMap elements: " + hashMap);

        // --- LinkedHashMap: Insertion order ---
        System.out.println("\n--- LinkedHashMap (Insertion Order) ---");
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(4, "David");
        linkedHashMap.put(1, "Alice");
        linkedHashMap.put(3, "Charlie");
        linkedHashMap.put(2, "Bob");
        System.out.println("LinkedHashMap elements: " + linkedHashMap);

        // --- TreeMap: Sorted key order ---
        System.out.println("\n--- TreeMap (Sorted Key Order) ---");
        Map<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(4, "David");
        treeMap.put(1, "Alice");
        treeMap.put(3, "Charlie");
        treeMap.put(2, "Bob");
        System.out.println("TreeMap elements: " + treeMap);
    }
}
