package com.gautamthapa.java8.stream;

import java.util.stream.Collector;
import java.util.stream.Stream;

public class CollectorExample {
    static void main() {
        /*
        A custom collector is needed when built-in collectors are not enough for your logic.
        Structure
        CollectorExample.of(
                supplier,
                accumulator,
                combiner,
                finisher
        ) */
        Collector<String, StringBuilder, String> collector = Collector.of(
                StringBuilder::new, StringBuilder::append, StringBuilder::append, StringBuilder::toString
        );

        String result = Stream.of("J","A","V","A").collect(collector);
        System.out.println(result);

    }
}
