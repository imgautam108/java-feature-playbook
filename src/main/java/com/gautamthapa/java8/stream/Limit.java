package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Limit {
    static void main() {
        // Limit the stream to the first 5 elements
        System.out.println("First 5 elements: " + IntStream.rangeClosed(1, 10)
                .limit(5)
                .boxed() // Convert IntStream to Stream<Integer>
                .toList());

        /*
         * Use cases
         * - pagination like behaviour
         * - limit number of results
         * - limit processing for performance reasons
         * - top N records
         * */

        // skip() + limit() to make pagination like behaviour
        List<Integer> page = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).stream()
                .skip(5) // Skip the first 5 elements
                .limit(3) // Limit to the next 3 elements
                .toList(); // Collect to a list

        System.out.println("Page 2 (elements 6 to 8): " + page);
    }
}
