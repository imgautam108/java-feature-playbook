package com.gautamthapa.java8.stream;

import java.util.List;
import java.util.stream.Collectors;

public class StreamGroupingByPartitioningBy{
    static void main() {
        // partitioningBy() is a special case of groupingBy() that partitions the input elements into two groups based on a given predicate. It returns a Map<Boolean, List<T>>, where the key is true for elements that satisfy the predicate and false for those that do not.

        // Example: Partitioning numbers into even and odd
        var numbers = List.of(1, 2, 3, 4, 5, 6);
        var partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Even numbers: " + partitioned.get(true));
        System.out.println("Odd numbers: " + partitioned.get(false));
    }
}
