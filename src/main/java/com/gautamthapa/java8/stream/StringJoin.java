package com.gautamthapa.java8.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringJoin {
    static void main() {
        // Collections.joining()
        List<String> techs = Stream.of("Java","Spring","Hibernate").toList();
        String result = techs.stream().collect(Collectors.joining(","));
        System.out.println(result);

        // With prefix and suffix
        String prefixSuffix = techs.stream().collect(Collectors.joining(",","[","]"));
        System.out.println(prefixSuffix);
    }
}
