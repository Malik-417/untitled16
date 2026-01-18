package org.skypro.skyshop.product;

import org.skypro.skyshop.category.ProductCategory;

public class FixPriceProduct extends Product {
    private static final int FIXED_PRICE = 100; // Фиксированная цена

    public FixPriceProduct(String name, ProductCategory category) {
        super(name, category); // Передаём оба параметра
    }

    @Override
    public int getPrice() {
        return FIXED_PRICE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String toString() {
        return getName() + ": Фиксированная цена " + FIXED_PRICE;
    }
}