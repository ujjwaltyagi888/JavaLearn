package com.learn.day08.functional;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaBasicsDemo {

    public static void main(String[] args) {
        // 1. Predicate: Takes an input, returns a boolean
        Predicate<String> isEmpty = s -> s.isEmpty();
        System.out.println("Is 'hello' empty? " + isEmpty.test("hello")); // false
        System.out.println("Is '' empty? " + isEmpty.test(""));       // true

        // 2. Function: Takes an input, returns an output
        Function<String, Integer> getLength = s -> s.length();
        System.out.println("Length of 'Java': " + getLength.apply("Java")); // 4

        // 3. Consumer: Takes an input, performs a side-effect (no return)
        Consumer<String> printUpperCase = s -> System.out.println(s.toUpperCase());
        printUpperCase.accept("test"); // prints "TEST"

        // 4. BinaryOperator: Takes two inputs of the same type, returns one output of the same type
        BinaryOperator<Integer> sum = (a, b) -> a + b;
        System.out.println("Sum of 5 and 7: " + sum.apply(5, 7)); // 12

        // 5. Method References (a shorthand for some lambdas)
        System.out.println("\n--- Method References ---");
        Function<String, Integer> getLengthRef = String::length; // Instance method on arbitrary object
        System.out.println("Length of 'Reference': " + getLengthRef.apply("Reference"));

        Consumer<String> printRef = System.out::println; // Instance method on a particular object
        printRef.accept("Printed with a method reference");
    }
}
