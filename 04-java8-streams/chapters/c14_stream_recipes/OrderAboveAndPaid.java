package c14_stream_recipes;

import java.util.List;

public class OrderAboveAndPaid {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(1, 2_500, true),
                new Order(2, 8_000, true),
                new Order(3, 15_000, true), // big order
                new Order(4, 4_200, false), // not paid
                new Order(5, 9_999, true));

        Boolean bigOrder = orders.stream().anyMatch(n -> n.getAmount() > 10000);

        System.out.println(bigOrder);

        Boolean allPaid = orders.stream().allMatch(Order::isPaid);

        System.out.println(allPaid);

    }

}
