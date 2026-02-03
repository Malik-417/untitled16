package org.skypro.skyshop;

import org.skypro.skyshop.category.ProductCategory;
import org.skypro.skyshop.content.Article;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Интернет‑магазин SkyShop ===\n");

        // 1. Создаём товары для поиска
        SimpleProduct milk = new SimpleProduct("Молоко", 80, ProductCategory.FOOD);
        SimpleProduct soap = new SimpleProduct("Мыло", 60, ProductCategory.BEAUTY);
        DiscountedProduct cheese = new DiscountedProduct("Сыр", ProductCategory.FOOD, 300, 20);

        // 2. Создаём статьи для поиска
        Article article1 = new Article("Польза молока", "Молоко содержит кальций и витамины.");
        Article article2 = new Article("Как выбрать мыло", "Смотрите на состав и pH.");
        Article article3 = new Article("Как выбрать сыр", "Смотрите на состав и pH.");

        // 3. Создаём поисковый движок (вместимость 10 элементов)
        SearchEngine engine = new SearchEngine(10);

        // 4. Добавляем товары и статьи в поиск
        engine.add(milk);
        engine.add(soap);
        engine.add(cheese);
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        // 5. Тестируем поиск
        System.out.println("1. Поиск по запросу 'молоко':");
        Searchable[] results1 = engine.search("молоко");
        System.out.println(Arrays.toString(results1));

        System.out.println("\n2. Поиск по запросу 'сыр':");
        Searchable[] results2 = engine.search("сыр");
        System.out.println(Arrays.toString(results2));

        System.out.println("\n3. Поиск по запросу 'состав':");
        Searchable[] results3 = engine.search("состав");
        System.out.println(Arrays.toString(results3));

        System.out.println("\n4. Поиск по запросу 'техника' (нет совпадений):");
        Searchable[] results4 = engine.search("техника");
        System.out.println(Arrays.toString(results4));

        System.out.println("\n5. Поиск по пустому запросу:");
        Searchable[] results5 = engine.search("");
        System.out.println(Arrays.toString(results5));

        // 6. Демонстрация getStringRepresentation()
        System.out.println("\n6. Примеры строкового представления:");
        System.out.println(milk.getStringRepresentation());
        System.out.println(article1.getStringRepresentation());

        // 7. Работа с корзиной
        System.out.println("\n=== Работа с корзиной ===");
        ProductBasket basket = new ProductBasket();

        // Добавляем товары в корзину
        basket.addProduct(milk);
        basket.addProduct(soap);
        basket.addProduct(cheese);

        // Добавляем новые товары
        SimpleProduct bread = new SimpleProduct("Хлеб", 50, ProductCategory.FOOD);
        DiscountedProduct chocolate = new DiscountedProduct("Шоколад", ProductCategory.FOOD, 120, 15);
        FixPriceProduct salt = new FixPriceProduct("Соль", ProductCategory.FOOD);

        basket.addProduct(bread);
        basket.addProduct(chocolate);
        basket.addProduct(salt);

        // Печатаем содержимое корзины
        System.out.println("\nСодержимое корзины:");
        basket.printBasketContents();

        // Удаляем товар
        System.out.println("\nУдаление товара 'Хлеб':");
        basket.removeProductByName("Хлеб");
        basket.printBasketContents();

        // Сортируем товары по цене
        System.out.println("\nСортировка товаров по цене:");
        basket.sortProductsByPrice();
        basket.printBasketContents();

        // Проверяем специальные товары
        System.out.println("\nКоличество специальных товаров: " + basket.getSpecialProductCount());

        // Находим самый дорогой товар
        System.out.println("\nСамый дорогой товар:");
        Product mostExpensive = basket.getMostExpensiveProduct();
        if (mostExpensive != null) {
            System.out.println(mostExpensive.toString());
        }

        // Очищаем корзину
        System.out.println("\nОчистка корзины:");
        basket.printBasketContents();
        System.out.println("Корзина пуста: " + (basket.getProductCount() == 0));
    }
}
