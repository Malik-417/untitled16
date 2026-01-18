package org.skypro.skyshop.product;

import org.skypro.skyshop.category.ProductCategory;

public class DiscountedProduct extends Product {
    private final int basePrice;
    private final int discountPercent;

    public DiscountedProduct(String name, ProductCategory category, int basePrice, int discountPercent) {
        super(name, category); // Передаём name и category в родительский конструктор
        this.basePrice = basePrice;
        this.discountPercent = discountPercent;
    }


    @Override
    public int getPrice() {
        return basePrice - (basePrice * discountPercent / 100);
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice() + " (" + discountPercent + "%)";
    }
}