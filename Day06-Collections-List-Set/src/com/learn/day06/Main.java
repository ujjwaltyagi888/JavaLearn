package com.learn.day06;

import com.learn.day06.list.ArrayListVsLinkedListDemo;
import com.learn.day06.set.SetVariantsDemo;
import com.learn.day06.set.EqualsHashContractDemo;

/**
 * Main entry point to run all Day 6 demos.
 *
 * Compile from Day06-Collections-List-Set/src:
 *   javac com/learn/day06/list/*.java com/learn/day06/set/*.java com/learn/day06/Main.java
 * Run:
 *   java com.learn.day06.Main
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Running All Day 6 Demos ---");

        System.out.println("\n\n--- Running ArrayListVsLinkedListDemo ---");
        ArrayListVsLinkedListDemo.main(args);

        System.out.println("\n\n--- Running SetVariantsDemo ---");
        SetVariantsDemo.main(args);

        System.out.println("\n\n--- Running EqualsHashContractDemo ---");
        EqualsHashContractDemo.main(args);

        System.out.println("\n--- All Demos Complete ---");
    }
}
