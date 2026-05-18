package com.gautamthapa.java8.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReduceAndCollect {
    static void main() {
        // reduce() used for immutable accumulation into a single value
        // like sum, max, min, product and combined string
        int sum = Stream.of(10, 20, 30, 40, 50).reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

         int max = Stream.of(10, 20, 30, 40, 50).reduce(Integer::max).orElseThrow();
        System.out.println("Max: " + max);


        // collect() used for mutable reduction into containers like List, Set, Map, grouped structures
        List<Integer> evens = Stream.of(1, 2, 3, 4, 5, 6)
                .filter(n -> n % 2 == 0)
                .toList(); // Collects the result into a List
        System.out.println("Evens: " + evens);
    }
}
