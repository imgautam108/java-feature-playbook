package com.gautamthapa.java8.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateElementInList {
    static void main() {
        List<Integer> numbers = Arrays.asList(2, 1, 2, 3, 1, 2, 4, 5);

        // safer Approach
        Set<Integer> duplicates = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println("Duplicates: " + duplicates);

        // Quick but stateful approach
        Set<Integer> seen = new HashSet<>();

        Set<Integer> duplicates2 = numbers.stream()
                .filter(n -> !seen.add(n)) // add returns false if the element was already in the set
                .collect(Collectors.toSet());

        System.out.println("Duplicates2: " + duplicates2);
        // second approach uses external mutable state. It is unsafe in parallel streams.
    }
}
