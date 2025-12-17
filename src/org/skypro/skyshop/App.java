package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;

public class App {
    public static void main(String[] args) {
        // Создание продуктов
        Product product1 = new Product("Молоко", 80);
        Product product2 = new Product("Хлеб", 50);
        Product product3 = new Product("Яйца", 120);
        Product product4 = new Product("Сыр", 200);
        Product product5 = new Product("Колбаса", 300);
        Product product6 = new Product("Шоколад", 100);

        // Создание корзины
        ProductBasket basket = new ProductBasket();

        System.out.println("=== Демонстрация работы корзины ===");
        System.out.println();

        // 1. Добавление продукта в корзину
        System.out.println("1. Добавление продукта в корзину:");
        basket.addProduct(product1);
        System.out.println("Добавлен: " + product1.getName());

        // 2. Добавление продукта в заполненную корзину
        System.out.println("\n2. Заполнение корзины:");
        basket.addProduct(product2);
        basket.addProduct(product3);
        basket.addProduct(product4);
        basket.addProduct(product5);

        System.out.println("\nПопытка добавить в заполненную корзину:");
        basket.addProduct(product6); // Должно появиться сообщение об ошибке

        // 3. Печать содержимого корзины с несколькими товарами
        System.out.println("\n3. Содержимое корзины:");
        basket.printBasketContents();

        // 4. Получение стоимости корзины с несколькими товарами
        System.out.println("\n4. Стоимость корзины: " + basket.getTotalCost() + " руб.");

        // 5. Поиск товара, который есть в корзине
        System.out.println("\n5. Поиск товара 'Хлеб': " + basket.containsProductByName("Хлеб"));

        // 6. Поиск товара, которого нет в корзине
        System.out.println("   Поиск товара 'Шоколад': " + basket.containsProductByName("Шоколад"));

        // 7. Очистка корзины
        System.out.println("\n6. Очистка корзины...");
        basket.clearBasket();

        // 8. Печать содержимого пустой корзины
        System.out.println("\n7. Содержимое пустой корзины:");
        basket.printBasketContents();

        // 9. Получение стоимости пустой корзины
        System.out.println("\n8. Стоимость пустой корзины: " + basket.getTotalCost() + " руб.");

        // 10. Поиск товара по имени в пустой корзине
        System.out.println("\n9. Поиск 'Молоко' в пустой корзине: " + basket.containsProductByName("Молоко"));

        // Дополнительная демонстрация
        System.out.println("\n=== Создание новой корзины для демонстрации ===");
        ProductBasket basket2 = new ProductBasket();

        basket2.addProduct(new Product("Чай", 150));
        basket2.addProduct(new Product("Кофе", 350));

        System.out.println("\nСодержимое второй корзины:");
        basket2.printBasketContents();
        System.out.println("Стоимость: " + basket2.getTotalCost() + " руб.");
    }
}