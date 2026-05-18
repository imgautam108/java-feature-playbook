package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;

public class SkipFirstNElements {
    static void main() {
        List<Integer> result = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).stream()
                .skip(5) // Skip the first 5 elements
                .toList(); // Collect to a list

        System.out.println("Elements after skipping the first 5: " + result);

        /*
        * Use cases
        * - pagination like behaviour
        * - ignore header rows
        * - ignore already processed items
        * */
    }
}
