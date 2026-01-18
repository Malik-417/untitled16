package org.skypro.skyshop;

import org.skypro.skyshop.category.ProductCategory;
import org.skypro.skyshop.content.Article;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Поиск в интернет‑магазине SkyShop ===\n");

        // Создаём товары
        SimpleProduct milk = new SimpleProduct("Молоко", 80, ProductCategory.FOOD);
        SimpleProduct soap = new SimpleProduct("Мыло", 60, ProductCategory.BEAUTY);
        DiscountedProduct cheese = new DiscountedProduct("Сыр", ProductCategory.FOOD, 300, 20);

        // Создаём статьи
        Article article1 = new Article("Польза молока", "Молоко содержит кальций и витамины.");
        Article article2 = new Article("Как выбрать мыло", "Смотрите на состав и pH.");
        Article article3 = new Article("Как выбрать сыр", "Смотрите на состав и pH.");
        // Создаём поисковый движок (вместимость 10 элементов)
        SearchEngine engine = new SearchEngine(10);

        // Добавляем товары в поиск
        engine.add(milk);
        engine.add(soap);
        engine.add(cheese);

        // Добавляем статьи в поиск
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        // Тестируем поиск с разными запросами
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


        // Демонстрация getStringRepresentation()
        System.out.println("\n6. Примеры строкового представления:");
        System.out.println(milk.getStringRepresentation());
        System.out.println(article1.getStringRepresentation());
    }
}

