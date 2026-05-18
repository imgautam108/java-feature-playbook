package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapVsPeek {
    static void main() {
        // map() transforms elements
        // peel() is mainly used for debugging and does not transform elements
        List<String> result = Arrays.asList("Alice", "Bob", "Charlie", "David")
                .stream().peek(s-> System.out.println("Before map: " + s))
                .map(String::toUpperCase)
                .peek(s-> System.out.println("After map: " + s))
                .collect(Collectors.toList());

    }
}
