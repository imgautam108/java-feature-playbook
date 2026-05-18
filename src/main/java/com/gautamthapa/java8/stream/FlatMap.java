package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;

public class FlatMap {
    static void main() {
        List<List<Integer>> list = Arrays.asList(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 4, 5, 6));

        List<Integer> flatList = list.stream()
                .flatMap(List::stream) // Flattens the stream of lists into a stream of integers
                .toList(); // Collects the result into a List

        System.out.println(flatList);
    }
}
