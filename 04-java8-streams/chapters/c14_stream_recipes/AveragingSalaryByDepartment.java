package c14_stream_recipes;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AveragingSalaryByDepartment {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("Ajay", 20, 30000, "IT"),
                new Employee("Rahul", 25, 45000, "HR"),
                new Employee("Vijay", 30, 60000, "Finance"),
                new Employee("Priya", 28, 52000, "IT"),
                new Employee("Sneha", 35, 75000, "Marketing"));

        employees.stream()
                .collect(
                        Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .forEach(e -> System.out.printf("%s: %.0f%n", e.getKey(), e.getValue()));

    }

}
