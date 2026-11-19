package c03_functional_interfaces;

import java.util.function.*;

/**
 * 04.03 · Functional interfaces
 * Handbook: Java 8 & Streams Handbook (java8.html#functional)
 *
 * Run: mvn -q -pl 04-java8-streams compile exec:java -Dexec.mainClass=c03_functional_interfaces.Practice
 */
public class Practice {

    public static void main(String[] args) {
        System.out.println("== Functional interfaces ==");
        
        Predicate<String> isLong = s -> s.length()>5;
    
        System.out.println(isLong.test("Hello, World!")); // true
        
        Function<String, Integer> length = String::length;
        System.out.println(length.apply("Hello, World!")); // 13
        
        Consumer<String> printer = System.out::println;
        printer.accept("Hello, World!"); // prints "Hello, World!"
        
        Supplier<String> helloSupplier = () -> "Hello, World!";
        System.out.println(helloSupplier.get()); // prints "Hello, World!"
        
        BiFunction<String, String, String> concat = (s1, s2) -> s1 + s2;
        System.out.println(concat.apply("Hello, ", "World!")); // prints "Hello, World!"
        
        UnaryOperator<Integer> square = x -> x * x;
        System.out.println(square.apply(5)); // prints 25
        
        BinaryOperator<Integer> sum = (x, y) -> x + y;
        System.out.println(sum.apply(5, 10)); // prints 15
        
        BiConsumer <String, String> biPrinter = (s1, s2) -> System.out.println(s1 + " " + s2);
        biPrinter.accept("Hello,", "World!"); // prints "Hello, World!"

    }
}
