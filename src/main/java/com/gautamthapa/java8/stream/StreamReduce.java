package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class StreamReduce {
    static void main() throws NoSuchFieldException {
        // Reduce is a terminal operation that takes a binary operator and applies it cumulatively to the elements of the stream, resulting in a single value.
        int sum= Stream.of(1, 2, 3, 4, 5)
                .reduce(0, Integer::sum); // Identity value is 0 and the accumulator is Integer::sum
        System.out.println("Sum: " + sum);

        int max= Stream.of(1, 2, 3, 4, 5)
                .reduce(Integer::max).orElseThrow(NoSuchFieldException::new);
        System.out.println("Max: " + max);

        // String concatenation
        String concatenated = Stream.of("J","A","V","A")
                .reduce("", String::concat);
        System.out.println("Concatenated: " + concatenated);
    }
}
