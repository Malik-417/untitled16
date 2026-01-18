package org.skypro.skyshop.product;

import org.skypro.skyshop.category.ProductCategory;

public class SimpleProduct extends Product {
    private final int price;

    public SimpleProduct(String name, int price, ProductCategory category) {
        super(name, category);
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }
}
