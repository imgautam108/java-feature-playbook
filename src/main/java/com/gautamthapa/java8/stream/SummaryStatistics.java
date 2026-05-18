package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SummaryStatistics {
    static void main() {
            // SummaryStatistics is a class that provides methods to calculate summary statistics such as count, sum, min, average, and max for a stream of numbers.
            // It is part of the java.util package and can be used with streams to perform various statistical operations on the data.

            // Example usage:
             IntSummaryStatistics stats = IntStream.of(1, 2, 3, 4, 5).summaryStatistics();
             IntSummaryStatistics stats2 = Stream.of(1, 2, 3, 4, 5).mapToInt(Integer::intValue).summaryStatistics();

             System.out.println("Count: " + stats.getCount());
             System.out.println("Sum: " + stats.getSum());
             System.out.println("Min: " + stats.getMin());
             System.out.println("Average: " + stats.getAverage());
             System.out.println("Max: " + stats.getMax());
    }
}
