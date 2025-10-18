package service;

import Interface.Shippable;
import model.cart.CartItem;

import java.util.ArrayList;
import java.util.List;

import java.util.stream.Collectors;

public class ShippingService {
    private static final double COST_PER_KG = 5.0; // $5 per kilogram

    public static double shippingCost(List<CartItem> shippableItem) {
        // Filter items that are shippable and calculate total weight
        double totalWeight = shippableItem.stream()
                .filter(item -> item.getProduct() instanceof Shippable)
                .mapToDouble(item -> {
                    Shippable shippableProduct = (Shippable) item.getProduct();
                    return shippableProduct.getWeight() * item.getQuantity();
                })
                .sum();

        return totalWeight / 1000 * COST_PER_KG;
    }

    public static void ship(List<Shippable> items) {
        System.out.println("** Shipment notice **");

        double totalWeight = 0;

        // Group items by name and count them
        List<String> processedNames = new ArrayList<>();

        for (Shippable item : items) {
            String name = item.getName();

            // Count how many of this item
            if (!processedNames.contains(name)) {
                int count = 0;
                double itemWeight = 0;

                for (Shippable s : items) {
                    if (s.getName().equals(name)) {
                        count++;
                        itemWeight = s.getWeight();
                    }
                }

                System.out.printf("%dx %-20s %6.0fg%n", count, name, itemWeight);
                totalWeight += itemWeight * count;
                processedNames.add(name);
            }
        }

        System.out.printf("%22s Total package weight %.1fkg%n", "", totalWeight / 1000.0);
        System.out.println();
    }

}
