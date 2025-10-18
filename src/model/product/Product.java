package model.product;


import Interface.Shippable;

abstract public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void reduceQuantity(int amount) {
        if (amount > quantity) {    // Checks if stock has enough quantity
            throw new IllegalArgumentException("Not enough quantity in stock!");
        }
        quantity -= amount;

    }

    public boolean isAvailable(int requestedQuantity) {
        return quantity >= requestedQuantity;
    }

    public String getName() {
        return name;
    }


    public double getPrice() {
        return price;
    }


    public int getQuantity() {
        return quantity;
    }

}
