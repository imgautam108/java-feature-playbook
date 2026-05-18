package com.gautamthapa.java8.stream;

import java.util.stream.IntStream;

public class StreamFindFirstFindAny {
    static void main() {
            // Create a stream of integers
            var numbers = IntStream.of(10, 20, 30, 40, 50);

            // Use findFirst to get the first element of the stream
            var firstNumber = numbers.findFirst();

            // Check if a value is present and print it
            if (firstNumber.isPresent()) {
                System.out.println("First number: " + firstNumber.getAsInt());
            } else {
                System.out.println("No numbers found.");
            }


            // findAny and findFirst can return the same result in sequential streams, but in parallel streams, findAny may return any element, while findFirst will always return the first element.
             var findAny = IntStream.of(10, 20, 30, 40, 50).parallel().findAny();
            var findFirst = IntStream.of(10, 20, 30, 40, 50).parallel().findFirst();
        System.out.println("Find Any: " + findAny.getAsInt());
        System.out.println("Find First: " + findFirst.getAsInt());
    }
}
