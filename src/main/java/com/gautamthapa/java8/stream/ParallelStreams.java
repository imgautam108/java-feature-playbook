package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.List;

public class ParallelStreams {
    static void main() {
        // Parallel streams divide the processing work across multiple threads using the ForkJoinPool
        // how to create - collection.parallelStream(), stream.parallel()

        // When they help
        /*
        * - Large datasets
        * - CPU-bound operations
        * - stateless processing
        * - independent elements
        * */

        /*
        * Avoid parallel streams when:
        * - Small datasets (overhead may outweigh benefits)
        * - I/O-bound operations (e.g., file or network access)
        * - Stateful operations (e.g., modifying shared data structures)
        * - Order-sensitive operations (e.g., sorting, grouping)
        * - Non-thread-safe data structures (e.g., ArrayList, HashMap without proper synchronization)
        * - Task has synchronization overhead
        * - performance has not been measured
        * */


        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5).parallelStream()
                .map(n -> n * n) // Square each number
                .toList(); // Collects the result into a List

        System.out.println(numbers);

        // Bad use example
        List<String> urls = Arrays.asList("a.com", "b.com", "c.com");

        urls.parallelStream().forEach(url -> callExternalApi(url));

        // this may create messy throughput, contention, and unpredictable behaviour.
        // Streams are not magic load balancers. They can help you utilize multiple cores, but they won't automatically make your code faster. Always measure performance and consider the specific use case before deciding to use parallel streams.


        // Parallel streams forEach() not ordered but if order required the used forEachOrdered()
        Arrays.asList(1, 2, 3, 4, 5).parallelStream()
                .forEachOrdered(System.out::println);

    }

    private static void callExternalApi(String url) {
        System.out.println("Calling external API: " + url);
    }
}
