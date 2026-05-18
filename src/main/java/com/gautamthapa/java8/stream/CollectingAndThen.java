package com.gautamthapa.java8.stream;

import com.gautamthapa.util.Employee;
import com.gautamthapa.util.Util;

import java.util.*;
import java.util.stream.Collectors;

public class CollectingAndThen {
    static void main() {
        /*
         * CollectingAndThen is a terminal operation that allows you to perform an additional transformation on the result of a collection operation.
         * It takes two arguments: a CollectorExample that performs the initial collection and a finishing function that transforms the collected result.
         * The finishing function is applied to the result of the CollectorExample, allowing you to further process or modify the collected data before returning it.
         * */
        // Example 1 - unmodifiable list
        List<String> result = Arrays.asList("Java", "Spring").stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
        System.out.println("Unmodifiable List: " + result);

        // Max in group without Optional
        List<Employee> employees = Util.getEmployees();
        Map<String, Employee> topByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary)), Optional::get
                )));
        System.out.println("Top employee by department: " + topByDept);
    }
}
