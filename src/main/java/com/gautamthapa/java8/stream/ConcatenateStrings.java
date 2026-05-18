package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ConcatenateStrings {
    static void main() {

        // using reduce()
        String result = java.util.stream.Stream.of("J","A","V","A")
                .reduce("", (s1, s2) -> s1 + s2);
        System.out.println(result);

        // using joining() and it is better and cleaner
        String result1 = Arrays.asList("J","A","V","A").stream()
                .collect(Collectors.joining());
        System.out.println(result1);
    }
}
