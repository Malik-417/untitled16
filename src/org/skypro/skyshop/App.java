package org.skypro.skyshop;

import org.skypro.skyshop.product.*;
import org.skypro.skyshop.basket.ProductBasket;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Интернет-магазин SkyShop ===");
        System.out.println("=== Демонстрация новой системы товаров ===\n");

        // Создание товаров разных типов
        SimpleProduct milk = new SimpleProduct("Молоко", 80);
        SimpleProduct bread = new SimpleProduct("Хлеб", 50);

        DiscountedProduct cheese = new DiscountedProduct("Сыр", 300, 20); // Скидка 20%
        DiscountedProduct chocolate = new DiscountedProduct("Шоколад", 120, 15); // Скидка 15%

        FixPriceProduct salt = new FixPriceProduct("Соль");
        FixPriceProduct sugar = new FixPriceProduct("Сахар");

        // Создание корзины
        ProductBasket basket = new ProductBasket();

        // 1. Добавление обычных товаров
        System.out.println("1. Добавление обычных товаров:");
        basket.addProduct(milk);
        basket.addProduct(bread);

        // 2. Добавление товаров со скидкой
        System.out.println("\n2. Добавление товаров со скидкой:");
        basket.addProduct(cheese);
        basket.addProduct(chocolate);

        // 3. Добавление товаров с фиксированной ценой
        System.out.println("\n3. Добавление товаров с фиксированной ценой:");
        basket.addProduct(salt);
        basket.addProduct(sugar);

        // 4. Печать содержимого корзины с новым форматом
        System.out.println("\n4. Печать содержимого корзины:");
        basket.printBasketContents();

        // 5. Проверка специальных товаров
        System.out.println("\n5. Количество специальных товаров: " + basket.getSpecialProductCount());

        // 6. Демонстрация удаления товара
        System.out.println("\n6. Удаление товара 'Хлеб':");
        basket.removeProductByName("Хлеб");

        // 7. Печать после удаления
        System.out.println("\n7. Содержимое корзины после удаления:");
        basket.printBasketContents();

        // 8. Поиск товаров
        System.out.println("\n8. Поиск товаров:");
        System.out.println("Есть ли 'Сыр' в корзине? " + basket.containsProductByName("Сыр"));
        System.out.println("Есть ли 'Масло' в корзине? " + basket.containsProductByName("Масло"));

        // 9. Получение самого дорогого товара
        System.out.println("\n9. Самый дорогой товар:");
        Product mostExpensive = basket.getMostExpensiveProduct();
        if (mostExpensive != null) {
            System.out.println(mostExpensive.toString());
        }

        // 10. Сортировка товаров по цене
        System.out.println("\n10. Сортировка товаров по цене:");
        basket.sortProductsByPrice();
        basket.printBasketContents();

        // 11. Очистка корзины и проверка
        System.out.println("\n11. Очистка корзины:");
        basket.clearBasket();

        System.out.println("\n12. Проверка пустой корзины:");
        basket.printBasketContents();
        System.out.println("Количество товаров: " + basket.getProductCount());
        System.out.println("Стоимость корзины: " + basket.getTotalCost());

        // 13. Создание еще одной корзины для демонстрации
        System.out.println("\n=== Создание второй корзины ===");
        ProductBasket basket2 = new ProductBasket();

        basket2.addProduct(new DiscountedProduct("Вино", 1000, 30));
        basket2.addProduct(new SimpleProduct("Вода", 40));
        basket2.addProduct(new FixPriceProduct("Перец"));

        System.out.println("\nСодержимое второй корзины:");
        basket2.printBasketContents();

        // Демонстрация полиморфизма
        System.out.println("\n=== Демонстрация полиморфизма ===");
        Product[] allProducts = {
                new SimpleProduct("Масло", 150),
                new DiscountedProduct("Кофе", 500, 10),
                new FixPriceProduct("Лавровый лист")
        };

        System.out.println("\nВсе товары в массиве:");
        for (Product product : allProducts) {
            System.out.println("- " + product.toString() +
                    " (специальный: " + product.isSpecial() + ")");
        }
    }
}