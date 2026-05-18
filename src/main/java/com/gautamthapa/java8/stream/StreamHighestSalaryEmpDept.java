package com.gautamthapa.java8.stream;

import com.gautamthapa.util.Employee;
import com.gautamthapa.util.Util;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamHighestSalaryEmpDept {
    static void main() {
        List<Employee> employees = Util.getEmployees();

        Map<String, Optional<Employee>> highestSalaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        System.out.println("Highest salary employee by department:");
        highestSalaryByDepartment.forEach((key, value) -> System.out.println(key + ": " + value));


        // Remove optional wrapper
        Map<String, Employee> highestSalaryByDepartmentWithoutOptional = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)), Optional::get)));
        System.out.println("Highest salary employee by department:");
        highestSalaryByDepartmentWithoutOptional.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
