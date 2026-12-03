package c14_stream_recipes;

public class Order {
    private int id;
    private double amount;
    private boolean paid;

    public Order(int id, double amount, boolean paid) {
        this.id = id;
        this.amount = amount;
        this.paid = paid;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }
}
