package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;

public class StreamPipeline {
    static void main() {
        /*
         * A stream pipeline consists of a source, zero or more intermediate operations, and a terminal operation.
         * The source is the data structure or generator that produces the elements of the stream.
         * Intermediate operations are transformations that produce another stream, allowing for method chaining.
         * Terminal operations produce a result or side-effect and mark the end of the stream processing.
         *
         * Example:
         * Stream.of(1, 2, 3, 4, 5) // Source
         *     .filter(n -> n % 2 == 0) // Intermediate operation
         *     .map(n -> n * n) // Intermediate operation
         *     .forEach(System.out::println); // Terminal operation
         *
         * In this example:
         * - The source is Stream.of(1, 2, 3, 4, 5)
         * - The intermediate operations are filter() and map()
         * - The terminal operation is forEach()
         */
        List<String> result = Arrays.asList("Java", "Spring", "Stream").stream() // Source
                .filter(s -> s.length() > 5) // Intermediate operation
                .map(String::toUpperCase) // Intermediate operation
                .sorted() // Intermediate operation
                .toList(); // Terminal operation
        System.out.println(result);
    }
}
