package org.skypro.skyshop;

import org.skypro.skyshop.category.ProductCategory;
import org.skypro.skyshop.content.Article;
import org.skypro.skyshop.exception.BestResultNotFoundException;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;

import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;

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

        // 3. Создаём поисковый движок
        SearchEngine engine = new SearchEngine();

        // 4. Добавляем товары и статьи в поиск
        engine.add(milk);
        engine.add(soap);
        engine.add(cheese);
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        // 5. Тестируем поиск
        System.out.println("1. Поиск по запросу 'молоко':");
        TreeMap<String, Searchable> results1 = engine.search("молоко");
        System.out.println(results1.values());

        System.out.println("\n2. Поиск по запросу 'сыр':");
        TreeMap<String, Searchable> results2 = engine.search("сыр");
        System.out.println(results2.values());

        System.out.println("\n3. Поиск по запросу 'состав':");
        TreeMap<String, Searchable> results3 = engine.search("состав");
        System.out.println(results3.values());

        System.out.println("\n4. Поиск по запросу 'техника' (нет совпадений):");
        TreeMap<String, Searchable> results4 = engine.search("техника");
        System.out.println(results4.values());

        System.out.println("\n5. Поиск по пустому запросу:");
        TreeMap<String, Searchable> results5 = engine.search("");
        System.out.println(results5.values());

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

        // Демонстрация удаления продукта по имени
        System.out.println("\n=== Демонстрация удаления продукта по имени ===");
        
        // Сценарий 1: Удаление существующего продукта
        System.out.println("\n--- Сценарий 1: Удаление существующего продукта ---");
        List<Product> removedProducts1 = basket.removeProductByName("Хлеб");
        System.out.println("Удаленные продукты:");
        for (Product product : removedProducts1) {
            System.out.println(product.toString());
        }
        System.out.println("\nСодержимое корзины после удаления:");
        basket.printBasketContents();
        
        // Сценарий 2: Удаление несуществующего продукта
        System.out.println("\n--- Сценарий 2: Удаление несуществующего продукта ---");
        List<Product> removedProducts2 = basket.removeProductByName("Неcуществующий товар");
        if (removedProducts2.isEmpty()) {
            System.out.println("Список пуст");
        }
        System.out.println("\nСодержимое корзины после попытки удаления:");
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

        // Демонстрация проверки данных
        System.out.println("\n=== Демонстрация проверки данных ===");

        // Проверка названия товара (null)
        try {
            new SimpleProduct(null, 100, ProductCategory.FOOD);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара: " + e.getMessage());
        }

        // Проверка названия товара (пустая строка)
        try {
            new SimpleProduct("", 100, ProductCategory.FOOD);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара: " + e.getMessage());
        }

        // Проверка названия товара (только пробелы)
        try {
            new SimpleProduct("   ", 100, ProductCategory.FOOD);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара: " + e.getMessage());
        }

        // Проверка цены товара (0)
        try {
            new SimpleProduct("Товар", 0, ProductCategory.FOOD);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара: " + e.getMessage());
        }

        // Проверка цены товара (отрицательная)
        try {
            new SimpleProduct("Товар", -50, ProductCategory.FOOD);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара: " + e.getMessage());
        }

        // Проверка базовой цены (0)
        try {
            new DiscountedProduct("Товар", ProductCategory.FOOD, 0, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара со скидкой: " + e.getMessage());
        }

        // Проверка базовой цены (отрицательная)
        try {
            new DiscountedProduct("Товар", ProductCategory.FOOD, -100, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара со скидкой: " + e.getMessage());
        }

        // Проверка процента скидки (меньше 0)
        try {
            new DiscountedProduct("Товар", ProductCategory.FOOD, 100, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара со скидкой: " + e.getMessage());
        }

        // Проверка процента скидки (больше 100)
        try {
            new DiscountedProduct("Товар", ProductCategory.FOOD, 100, 105);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании товара со скидкой: " + e.getMessage());
        }

        // Проверка названия статьи (null)
        try {
            new Article(null, "Текст статьи");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании статьи: " + e.getMessage());
        }

        // Проверка названия статьи (пустая строка)
        try {
            new Article("", "Текст статьи");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании статьи: " + e.getMessage());
        }

        // Проверка названия статьи (только пробелы)
        try {
            new Article("   ", "Текст статьи");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании статьи: " + e.getMessage());
        }

        // Проверка текста статьи (null)
        try {
            new Article("Название статьи", null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании статьи: " + e.getMessage());
        }

        // Добавляем дополнительные статьи для тестирования
        Article article4 = new Article("Молоко", "Молоко - полезный продукт. Молоко содержит кальций. Молоко укрепляет кости.");
        Article article5 = new Article("Сыр", "Сыр - вкусный продукт. Сыр содержит белок. Сыр можно есть с хлебом.");
        engine.add(article4);
        engine.add(article5);

        // Сценарий 1: когда нужный объект существует
        System.out.println("\n--- Сценарий 1: Найден подходящий результат ---");
        try {
            Searchable bestMatch1 = engine.findBestMatch("молоко");
            System.out.println("Самый подходящий элемент для 'молоко': " + bestMatch1.getName());
        } catch (BestResultNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Searchable bestMatch2 = engine.findBestMatch("сыр");
            System.out.println("Самый подходящий элемент для 'сыр': " + bestMatch2.getName());
        } catch (BestResultNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Сценарий 2: когда метод выбрасывает исключение
        System.out.println("\n--- Сценарий 2: Не найден подходящий результат ---");
        try {
            Searchable bestMatch3 = engine.findBestMatch("техника");
            System.out.println("Самый подходящий элемент для 'техника': " + bestMatch3.getName());
        } catch (BestResultNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Searchable bestMatch4 = engine.findBestMatch("");
            System.out.println("Самый подходящий элемент для пустого запроса: " + bestMatch4.getName());
        } catch (BestResultNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

    }
}
