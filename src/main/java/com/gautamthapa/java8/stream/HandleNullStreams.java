package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class HandleNullStreams {
    static void main() {
        List<String> names = Arrays.asList("Java", null, "Spring");

        // below throws NullPointerException because of the null element in the stream
//        List<String> uppercases = names.stream()
//                .map(String::toUpperCase) // Convert to uppercase
//                .toList(); // Collect the result into a List
//
//        System.out.println(uppercases);

        // Correct way null pointer handling
        List<String> uppercases2 = names.stream()
                .filter(Objects::nonNull) // Filter out null values
                .map(String::toUpperCase)
                .toList();
        System.out.println(uppercases2);
    }
}
