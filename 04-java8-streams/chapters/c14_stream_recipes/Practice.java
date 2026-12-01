package c14_stream_recipes;

import java.util.Comparator;
import java.util.List;

/**
 * 04.14 · 18 real-world recipes
 * Handbook: Java 8 & Streams Handbook (java8.html#recipes)
 *
 * Run: mvn -q -pl 04-java8-streams compile exec:java
 * -Dexec.mainClass=c14_stream_recipes.Practice
 */
public class Practice {

    public static void main(String[] args) {
        System.out.println("== 18 real-world recipes ==");

        List<Employee> employees = List.of(
                new Employee("Alice", 30, 70000),
                new Employee("Alice2", 30, 70000),
                new Employee("Bob", 25, 50000),
                new Employee("Charlie", 35, 80000),
                new Employee("David", 28, 60000));

        // top 3 highest paid employees

        List<String> top3Employees = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .map(Employee::getName).toList();

        System.out.println(top3Employees);

    }
}
