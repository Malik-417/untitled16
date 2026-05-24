package org.skypro.skyshop.product;

import org.skypro.skyshop.category.ProductCategory;
import org.skypro.skyshop.search.Searchable;


public abstract class Product implements Searchable {
    private final String name;
    private final ProductCategory category;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return java.util.Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name);
    }

    public Product(String name, ProductCategory category) {
        this.name = name;
        this.category = category;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSearchTerm() {
        return name; // Поиск только по названию товара
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getStringRepresentation() {
        return getName() + " — " + getContentType() + " [" + category.getDisplayName() + "]";
    }

    public abstract int getPrice();
    public boolean isSpecial() { return false; }

    @Override
    public String toString() {
        return name + ": " + getPrice();
    }
}