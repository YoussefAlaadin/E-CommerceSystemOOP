package model.product;

import Interface.Shippable;

import java.time.LocalDate;

public class NonShippableExpirableProduct extends ExpirableProduct{

    public NonShippableExpirableProduct(String name, double price, int quantity, LocalDate expirationDate) {
        super(name, price, quantity, expirationDate);
    }


}
