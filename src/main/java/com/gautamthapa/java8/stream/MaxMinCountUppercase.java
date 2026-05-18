package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class MaxMinCountUppercase {
    static void main() {
        // max
        int max = Arrays.asList(10, 40, 20, 50, 30).stream()
                .max(Integer::compareTo) // Find max
                .orElseThrow(); // Handle empty stream
        System.out.println("Max: " + max);

        int max2 = Arrays.asList(10, 40, 20, 90, 30).stream()
                .mapToInt(Integer::intValue) // Convert to IntStream
                .max() // Find max
                .orElseThrow(); // Handle empty stream
        System.out.println("Max: " + max2);


        // min
        int min = Arrays.asList(10, 40, 20, 50, 30).stream()
                .min(Integer::compareTo) // Find min
                .orElseThrow(); // Handle empty stream
        System.out.println("Min: " + min);

        int min2 = Arrays.asList(5, 40, 20, 50, 30).stream()
                .mapToInt(Integer::intValue) // Convert to IntStream
                .min() // Find min
                .orElseThrow(); // Handle empty stream
        System.out.println("Min: " + min2);


        // count
        long count = Arrays.asList(10, 40, 20, 50, 30).stream()
                .filter(n -> n > 25) // Filter numbers greater than 25
                .count(); // Count the elements
        System.out.println("Count of numbers greater than 25: " + count);


        // uppercase
        List<String> uppercaseNames = Arrays.asList("Alice", "Bob", "Charlie").stream()
                .filter(Objects::nonNull)
                .map(String::toUpperCase) // Convert to uppercase
                .toList(); // Collect to a list
        System.out.println("Uppercase Names: " + uppercaseNames);
    }
}
