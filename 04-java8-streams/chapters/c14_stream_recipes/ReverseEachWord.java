package c14_stream_recipes;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseEachWord {

    public static void main(String[] args) {

        String out = Arrays.stream("java stream is fun ".split(" "))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println(out);

    }

}
