package c14_stream_recipes;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HighestPaidEmployeeInEachDepartment {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("Ajay", 20, 30000, "IT"),
                new Employee("Rahul", 25, 45000, "HR"),
                new Employee("Vijay", 30, 60000, "Finance"),
                new Employee("Priya", 28, 52000, "IT"),
                new Employee("Sneha", 35, 75000, "Marketing"));

        Map<String, Employee> maxSalary = employees.stream()
                .collect(Collectors
                        .toMap(Employee::getDepartment,
                                Function.identity(),
                                BinaryOperator.maxBy(Comparator.comparingDouble(Employee::getSalary))));
        System.out.println(maxSalary);
    }

}
