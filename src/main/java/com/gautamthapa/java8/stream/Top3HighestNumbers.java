package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Top3HighestNumbers {
    static void main() {
        List<Integer> numbers = Arrays.asList(10, 40, 20, 50, 30);

        List<Integer> top3HighestNumbers = numbers.stream()
            .sorted((a, b) -> b.compareTo(a)) // Sort in descending order
            .limit(3) // Limit to top 3
            .toList(); // Collect to a list
        System.out.println("Top 3 highest numbers: " + top3HighestNumbers);

        // or
        List<Integer> top3 = numbers.stream().sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
        System.out.println("Top 3 highest numbers: " + top3);
    }
}
