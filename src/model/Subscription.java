package model;

public class Subscription {

    private String type;
    private double price;

    public Subscription(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public double calculatePrice() {
        return price;
    }

    public String getType() {
        return type;
    }
}