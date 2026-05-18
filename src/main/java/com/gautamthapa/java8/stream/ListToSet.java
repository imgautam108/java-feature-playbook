package com.gautamthapa.java8.stream;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ListToSet {
    static void main() {
        // Collectors.toSet()
        // It does not garantee specific set implementation
        Set<Integer> set = Arrays.asList(1,2,2,3,4,4).stream()
                .collect(Collectors.toSet());
        System.out.println(set);

        // LinkedHashSet
        Set<Integer> linkedHashSet = Arrays.asList(1,2,2,3,4,4).stream()
                .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(linkedHashSet);
    }
}
