package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;

public class AllMatchAnyMatchNoneMatch {
    static void main() {
        // allMatch()
        boolean allPositive = Stream.of(1, 2, 3, 4, 5,-1, 6, 7, 8, 9)
                .allMatch(n -> n > 0); // Check if all numbers are positive
        System.out.println("All numbers are positive: " + allPositive);

        // anyMatch()
        boolean anyNegative = Arrays.asList(1, 2, 3, 4, 5,-1, 6, 7, 8, 9).stream()
                .anyMatch(n -> n < 0); // Check if any number is negative
        System.out.println("Any number is negative: " + anyNegative);

        // noneMatch()
        boolean noneNull = Arrays.asList("Java", null,"Stream", "API").stream()
                .noneMatch(Objects::isNull); // Check if no string is null
        System.out.println("No string is null: " + noneNull);
    }
}
