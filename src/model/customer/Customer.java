package model.customer;

import model.cart.Cart;

public class Customer {
    private String name;
    private Double balance;
    private Cart cart;

    public Customer(String name, Double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public Double getBalance() {
        return balance;
    }

    public void deductBalance(double amount) {
        balance -= amount;
        System.out.println("Deducted " + amount + " from " + name + "'s balance");
        System.out.println(name + "'s balance is now " + balance);
    }

    public boolean hasEnoughBalance(double amount){
        return balance >= amount;
    }

    public Cart getCart() {
        return cart;
    }
}
