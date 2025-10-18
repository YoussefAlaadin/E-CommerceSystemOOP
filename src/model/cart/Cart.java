package model.cart;

import model.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void add(Product product, int quantity) {
        if (!product.isAvailable(quantity)) {
            System.out.println("Not Enough quantity available for: " + product.getName());
            return;
        }

        items.add(new CartItem(product, quantity));
        product.reduceQuantity(quantity); // Reduce the quantity in stock
    }

    public List<CartItem> getItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }



    public void clear() {
        items.clear();
    }

    public void remove(Product product) {
        items.removeIf(item -> item.getProduct().equals(product));
        if (isEmpty()) {
            System.out.println("Cart is empty");
        }
    }

    public void displayCart() {
        if (isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\n=== Shopping Cart ===");
        for (CartItem item : items) {
            System.out.printf("%dx %s - $%.2f each - Total: $%.2f%n",
                    item.getQuantity(),
                    item.getProduct().getName(),
                    item.getProduct().getPrice(),
                    item.getTotalPrice());
        }
        System.out.println("====================\n");
    }
}

