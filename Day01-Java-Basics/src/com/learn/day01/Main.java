package com.learn.day01;

import com.learn.day01.equality.Person;
import com.learn.day01.immutability.ImmutablePerson;

import java.util.HashMap;
import java.util.HashSet;

/**
 * Main class to demonstrate Day 1 concepts.
 *
 * To compile and run from the 'src' directory:
 * 1. Compile all .java files:
 *    javac com/learn/day01/*.java com/learn/day01/equality/*.java com/learn/day01/immutability/*.java
 * 2. Run the Main class:
 *    java com.learn.day01.Main
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("--- Day 1: Java Basics Demonstrations ---");

        // 1. == vs .equals() and hashCode()
        demonstrateEquality();

        // 2. Immutability
        demonstrateImmutability();

        // 3. final keyword demonstration
        demonstrateFinal();

        System.out.println("\n--- Demonstrations Complete ---");
    }

    private static void demonstrateEquality() {
        System.out.println("\n1. Demonstrating == vs .equals() and hashCode()");

        // String pool makes s1 and s2 point to the same object
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");

        System.out.println("s1 == s2: " + (s1 == s2)); // true (both from string pool)
        System.out.println("s1 == s3: " + (s1 == s3)); // false (s3 is a new object)
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true (content is the same)

        // Custom objects
        Person p1 = new Person("Alice", 30);
        Person p2 = new Person("Alice", 30);
        Person p3 = p1;

        System.out.println("\nCustom Person objects:");
        System.out.println("p1 == p2: " + (p1 == p2)); // false (different objects)
        System.out.println("p1.equals(p2): " + p1.equals(p2)); // true (content is the same, equals overridden)
        System.out.println("p1 == p3: " + (p1 == p3)); // true (same object reference)

        // HashMap and HashSet behavior
        HashMap<Person, String> personMap = new HashMap<>();
        personMap.put(p1, "Engineer");
        // We can retrieve the value with an "equal" but different object
        System.out.println("Value for p2 in map: " + personMap.get(p2)); // "Engineer"

        HashSet<Person> personSet = new HashSet<>();
        personSet.add(p1);
        System.out.println("Set contains p2: " + personSet.contains(p2)); // true
    }

    private static void demonstrateImmutability() {
        System.out.println("\n2. Demonstrating Immutability");

        ImmutablePerson immutableP1 = new ImmutablePerson("Bob", 40, new java.util.Date());
        System.out.println("Original person: " + immutableP1);

        // Try to modify the date via the getter
        java.util.Date dateFromGetter = immutableP1.getDob();
        dateFromGetter.setTime(0); // Modify the returned Date object

        System.out.println("Person after modifying date from getter: " + immutableP1);
        System.out.println("Note: The original object's date is unchanged due to defensive copying.");
    }

    private static void demonstrateFinal() {
        System.out.println("\n3. Demonstrating 'final' keyword");
        final int finalPrimitive = 10;
        // finalPrimitive = 20; // This would cause a compilation error

        final Person finalReference = new Person("Charlie", 25);
        // finalReference = new Person("David", 50); // This would cause a compilation error

        // But we CAN modify the state of the object it refers to
        finalReference.setAge(26);
        System.out.println("Modified final reference's object: " + finalReference);
    }
}
