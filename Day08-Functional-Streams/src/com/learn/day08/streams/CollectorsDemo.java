package com.learn.day08.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsDemo {

    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Alice", "London"),
                new Person("Bob", "New York"),
                new Person("Charlie", "London"),
                new Person("David", "Tokyo")
        );

        // --- groupingBy: Group people by city ---
        System.out.println("--- groupingBy Demo ---");
        Map<String, List<Person>> peopleByCity = people.stream()
                .collect(Collectors.groupingBy(Person::getCity));
        System.out.println("People grouped by city: " + peopleByCity);

        // --- partitioningBy: Partition people into two groups ---
        System.out.println("\n--- partitioningBy Demo ---");
        Map<Boolean, List<Person>> partitioned = people.stream()
                .collect(Collectors.partitioningBy(p -> p.getCity().equals("London")));
        System.out.println("People from London: " + partitioned.get(true));
        System.out.println("People not from London: " + partitioned.get(false));

        // --- joining: Join all names into a single string ---
        System.out.println("\n--- joining Demo ---");
        String allNames = people.stream()
                .map(Person::getName)
                .collect(Collectors.joining(", "));
        System.out.println("All names: " + allNames);
    }
}

class Person {
    private final String name;
    private final String city;

    public Person(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return name; // Simple representation for printing
    }
}
