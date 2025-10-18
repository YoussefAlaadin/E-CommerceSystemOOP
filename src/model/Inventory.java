package model;

import model.product.Product;

import java.util.Map;

public class Inventory {
    private Map<String, Product> products;

    public Inventory(Map<String, Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        products.put(product.getName(), product);
    }

    public Product getProduct(String name) {
        return products.get(name);
    }

    public void displayInventory() {
        System.out.println("=== Current Inventory ===");
        for (Product product : products.values()) {
            System.out.println(product.getName() + " - $" + product.getPrice() +
                    " - Stock: " + product.getQuantity());
        }
        System.out.println("========================\n");
    }
}
