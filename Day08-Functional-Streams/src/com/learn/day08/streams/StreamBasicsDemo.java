package com.learn.day08.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamBasicsDemo {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna", "David");

        // --- Basic Pipeline: filter -> map -> sorted -> collect ---
        System.out.println("--- Basic Stream Pipeline ---");
        List<String> result = names.stream()
                .filter(name -> name.length() > 3)    // Keep names longer than 3 chars
                .map(String::toUpperCase)             // Convert to uppercase
                .sorted()                             // Sort alphabetically
                .collect(Collectors.toList());        // Collect into a new list
        System.out.println("Result: " + result);

        // --- flatMap ---
        System.out.println("\n--- flatMap Demo ---");
        List<String> sentences = Arrays.asList("hello world", "java streams are powerful");
        List<String> uniqueWords = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" "))) // Creates a stream of words for each sentence
                .distinct()                                              // Get unique words
                .collect(Collectors.toList());
        System.out.println("Unique words: " + uniqueWords);

        // --- reduce ---
        System.out.println("\n--- reduce Demo ---");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.stream()
                .reduce(0, (accumulator, element) -> accumulator + element); // Start with 0, add each element
        System.out.println("Sum of numbers: " + sum);
    }
}
