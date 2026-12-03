package c14_stream_recipes;

import java.util.List;

public class FlattenAndDeDuplicateList {

    public static void main(String[] args) {

        List<Post> posts = List.of(
                new Post("Java Streams Guide", List.of("Java", "Streams", "Backend")),
                new Post("Spring Boot Basics", List.of("java", "Spring", "Backend")),
                new Post("React Hooks Intro", List.of("React", "Frontend", "JavaScript")),
                new Post("Fullstack Project", List.of("JAVA", "React", "Fullstack")),
                new Post("Docker for Devs", List.of("Docker", "DevOps", "backend")));

        List<String> allTags = posts.stream()
                .flatMap(e -> e.getTags().stream())
                .map(String::toLowerCase).distinct()
                .sorted().toList();

        System.out.println(allTags);

    }

}
