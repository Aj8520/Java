package c14_stream_recipes;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SecondHighestSalary {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("Alice", 30, 70000),
                new Employee("Alice2", 30, 70000),
                new Employee("Bob", 25, 50000),
                new Employee("Charlie", 35, 80000),
                new Employee("David", 28, 60000));

        Optional<Double> secondHigestSalary = employees.stream().map(Employee::getSalary).distinct()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst();

        System.out.println(secondHigestSalary.get());

    }

}
