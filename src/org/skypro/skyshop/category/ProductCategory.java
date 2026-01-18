package org.skypro.skyshop.category;


public enum ProductCategory {
    FOOD("Продукты"),
    BEAUTY("Красота и гигиена"),
    ELECTRONICS("Электроника"),
    CLOTHING("Одежда"),
    HOUSEHOLD("Хозтовары");


    private final String displayName;


    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
