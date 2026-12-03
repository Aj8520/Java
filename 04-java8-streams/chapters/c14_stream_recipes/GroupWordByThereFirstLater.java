package c14_stream_recipes;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class GroupWordByThereFirstLater {

    public static void main(String[] args) {

        List<String> words = List.of(
                "banana", "apple", "cherry", "avocado", "blueberry",
                "date", "carrot", "apricot", "broccoli", "cucumber");

        Map<Character, List<String>> groupWords = words.stream()
                .collect(Collectors.groupingBy(e -> e.charAt(0), TreeMap::new, Collectors.toList()));

        System.out.println(groupWords);

    }

}
