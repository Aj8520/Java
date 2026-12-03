package c14_stream_recipes;

import java.util.stream.IntStream;

public class SumOfSquareOfEvenNumber {

    public static void main(String[] args) {

        Integer sumOfEvenNumber = IntStream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .filter(n -> n % 2 == 0)
                .map(n -> n * n).sum();

        System.out.println(sumOfEvenNumber);

    }

}
