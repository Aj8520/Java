package c14_stream_recipes;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOfEachCharacter {

    public static void main(String[] args) {

        Map<Character, Long> frequencyMap = "AjayJadhav".chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        System.out.println(frequencyMap);
    }

}
