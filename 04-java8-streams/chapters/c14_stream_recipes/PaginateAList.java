package c14_stream_recipes;

import java.util.List;
import java.util.stream.IntStream;

public class PaginateAList {

    public static void main(String[] args) {

        List<Product> products = IntStream.rangeClosed(1, 55)
                .mapToObj(i -> new Product(i, "product -" + i, i * 200))
                .toList();

        int page = 3, size = 20;

        List<Product> paginatedList = products.stream()
                .skip((long) (page - 1) * size)
                .limit(size).toList();

        System.out.println("Items on page " + page + ": " + paginatedList.size());
        System.out.println(paginatedList);

    }

}
