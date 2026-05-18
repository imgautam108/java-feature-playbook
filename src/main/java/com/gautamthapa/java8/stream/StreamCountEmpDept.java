package com.gautamthapa.java8.stream;

import com.gautamthapa.util.Employee;
import com.gautamthapa.util.Util;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamCountEmpDept {
    static void main() {
        List<Employee> employees = Util.getEmployees();

        Map<String, Long> employeeCountByDepartment = employees
                .stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("Employee count by department:");
        employeeCountByDepartment.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}
