package com.gautamthapa.java8.stream;

import com.gautamthapa.util.Employee;
import com.gautamthapa.util.Util;

import java.util.List;

public class EmployeeSalaryCondition {
    static void main() {
        List<Employee> employees = Util.getEmployees();

        List<String> result = employees.stream()
                .filter(e -> e.getSalary() > 60000) // Filter employees with salary greater than 50000
                .map(Employee::getFirstName)
                .sorted()
                .toList();
        System.out.println(result);
    }
}
