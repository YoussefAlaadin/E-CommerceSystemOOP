package service;

import Interface.Shippable;
import model.cart.Cart;
import model.cart.CartItem;
import model.customer.Customer;
import model.product.ExpirableProduct;
import model.product.Product;

import java.util.ArrayList;
import java.util.List;

public class CheckoutService {

    public boolean checkout(Customer customer, Cart cart) {

        if (cart.isEmpty()) {
            System.out.println("ERROR: Cart is empty! Cannot checkout.");
            return false;
        }

        //  Check for expired products
        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            if (product instanceof ExpirableProduct) {
                ExpirableProduct expirable = (ExpirableProduct) product;
                if (expirable.isExpired()) {
                    System.out.println("ERROR: Product '" + product.getName() +
                            "' is expired (Exp: " + expirable.getExpirationDate() + ")");
                    return false;
                }
            }
        }

        // Check for out of stock products
        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            if (!product.isAvailable(item.getQuantity())) {
                System.out.println("ERROR: Product '" + product.getName() +
                        "' is out of stock. Available: " + product.getQuantity() +
                        ", Requested: " + item.getQuantity());
                return false;
            }
        }

        // Calculate shipping fee
        double shippingFee = ShippingService.shippingCost(cart.getItems());

        // Calculate subtotal
        double subTotal = calculateSubTotal(cart);

        // Calculate total
        double total = subTotal + shippingFee;

        // Check customer has enough balance
        if (!customer.hasEnoughBalance(total)) {
            System.out.printf("   Required: $%.2f | Available: $%.2f | Short: $%.2f%n",
                    total,
                    customer.getBalance(),
                    total - customer.getBalance());
            System.out.print("ERROR: Insufficient balance!");
            return false;
        }

        // After all checks, proceed to charge customer

        // Deduct balance from customer
        customer.deductBalance(total);

        // Decrease product quantity from inventory
        cart.getItems().forEach(item -> item.getProduct().reduceQuantity(item.getQuantity()));
        // Get shippable items for shipping service
        List<Shippable> shippableItems = getShippableItems(cart);

        // Send to shipping service if there are shippable items
        if (!shippableItems.isEmpty()) {
            ShippingService.ship(shippableItems);
        }
        // print receipt
        printReceipt(cart, subTotal, shippingFee, total);
        // Print customer's current balance
        System.out.println("Customer's current balance is now $" + customer.getBalance());

        // Clear cart
        cart.clear();
        return true;
    }

    // Calculate subtotal
    private double calculateSubTotal(Cart cart) {
        return cart.getItems().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    // Print the receipt
    private void printReceipt(Cart cart, double subtotal,
                              double shippingFee, double totalAmount) {
        // Print each item
        for (CartItem item : cart.getItems()) {
            System.out.printf("%dx %-25s %6.0f%n",
                    item.getQuantity(),
                    item.getProduct().getName(),
                    item.getTotalPrice());
        }

        System.out.println("----------------------------------------");
        System.out.printf("Subtotal%27s%6.0f%n", "", subtotal);
        System.out.printf("Shipping%27s%6.0f%n", "", shippingFee);
        System.out.printf("Amount%29s%6.0f%n", "", totalAmount);
        System.out.println();
    }
    private List<Shippable> getShippableItems(Cart cart) {
        List<Shippable> shippableItems = new ArrayList<>();

        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            if (product instanceof Shippable) {
                // Add the product multiple times based on quantity
                for (int i = 0; i < item.getQuantity(); i++) {
                    shippableItems.add((Shippable) product);
                }
            }
        }

        return shippableItems;
    }
}
