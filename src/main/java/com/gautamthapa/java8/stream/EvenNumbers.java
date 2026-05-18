package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;

public class EvenNumbers {
    static void main() {
        List<Integer> evens = Arrays.asList(1, 2, 3, 4, 5).stream()
                .filter(n -> n % 2 == 0) // Filter even numbers
                .toList(); // Collect to a list
        System.out.println(evens);

        List<Integer> odds = Arrays.asList(1, 2, 3, 4, 5).stream()
                .filter(n -> n % 2 != 0) // Filter odd numbers
                .toList(); // Collect to a list
        System.out.println(odds);
    }
}
