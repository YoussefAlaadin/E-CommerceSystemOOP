import model.cart.Cart;
import model.customer.Customer;
import model.product.NonShippableProduct;
import model.product.Product;
import model.product.ShippableExpirableProduct;
import model.product.ShippableProduct;
import service.CheckoutService;

import java.time.LocalDate;


public class ECommerceSystem {
    public static void main(String[] args) {
        System.out.println("\n\n            E-COMMERCE SYSTEM - FULL DEMO       \n");

        // Create products
        Product cheese = new ShippableExpirableProduct(
                "Cheese", 100.0, 50, LocalDate.of(2025, 11, 30), 400.0
        );

        Product biscuits = new ShippableExpirableProduct(
                "Biscuits", 150.0, 30, LocalDate.of(2025, 12, 15), 700.0
        );

        Product tv = new ShippableProduct(
                "TV", 5000.0, 10, 15000.0
        );

        Product scratchCard = new NonShippableProduct(
                "Mobile Scratch Card", 50.0, 100
        );

        // Create customer
        Customer customer = new Customer("John Doe", 10000.0);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Initial Balance: $" + customer.getBalance());
        System.out.println();

        // Create cart
        Cart cart = new Cart();

        // Add items (matching the project example)
        System.out.println("=== Adding Items to Cart ===");
        cart.add(cheese, 2);
        cart.add(biscuits, 1);
        cart.add(scratchCard, 1);
        System.out.println();

        // Checkout
        CheckoutService checkoutService = new CheckoutService();
        System.out.println("=== Processing Checkout ===\n");
        checkoutService.checkout(customer, cart);

        System.out.println("Final Balance: $" + customer.getBalance());

        // ============================================
        // ADDITIONAL TEST SCENARIOS
        // ============================================

        System.out.println("       ERROR SCENARIOS DEMO            ");

        // Test 1: Empty Cart
        System.out.println("--- Test 1: Empty Cart ---");
        Cart emptyCart = new Cart();
        Customer customer2 = new Customer("Alice", 5000.0);
        checkoutService.checkout(customer2, emptyCart);

        // Test 2: Insufficient Balance
        System.out.println("\n--- Test 2: Insufficient Balance ---");
        Cart cart2 = new Cart();
        Customer poorCustomer = new Customer("Bob", 100.0);
        cart2.add(tv, 1);
        checkoutService.checkout(poorCustomer, cart2);

        // Test 3: Expired Product
        System.out.println("\n--- Test 3: Expired Product ---");
        Product expiredProduct = new ShippableExpirableProduct(
                "Expired Milk", 80.0, 10, LocalDate.of(2025, 1, 1), 1000.0
        );
        Cart cart3 = new Cart();
        Customer customer3 = new Customer("Charlie", 5000.0);
        cart3.add(expiredProduct, 1);
        checkoutService.checkout(customer3, cart3);

        // Test 4: Out of Stock
        System.out.println("\n--- Test 4: Out of Stock ---");
        Product limitedProduct = new ShippableProduct(
                "Limited TV", 5000.0, 0, 15000.0
        );
        Cart cart4 = new Cart();
        Customer customer4 = new Customer("Diana", 10000.0);
        cart4.add(limitedProduct, 1);

    }

}