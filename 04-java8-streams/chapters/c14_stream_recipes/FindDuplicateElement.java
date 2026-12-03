package c14_stream_recipes;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDuplicateElement {
    public static void main(String[] args) {

        Set<Integer> seen = new HashSet<>();

        Set<Integer> dup = Stream.of(1, 2, 3, 4, 4, 5, 5)
                .filter(c -> !seen.add(c))
                .collect(Collectors.toSet());

        System.out.println(dup);

        List<Integer> number = List.of(1, 1, 2, 3, 3, 4, 5);

        Set<Integer> dup2 = number.stream()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(c -> c.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toSet());

        System.out.println(dup2);

    }
}