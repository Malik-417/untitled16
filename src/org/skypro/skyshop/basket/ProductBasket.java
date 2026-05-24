package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ProductBasket {
    private final Map<String, List<Product>> products;

    public ProductBasket() {
        this.products = new HashMap<>();
    }


    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Нельзя добавить null продукт");
            return;
        }
        
        // Используем computeIfAbsent для создания списка при необходимости
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
        System.out.println("Добавлен товар: " + product.getName());
    }

    // Метод удаления продукта по имени
    public List<Product> removeProductByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Нельзя удалить продукт с пустым именем");
            return new ArrayList<>();
        }
        
        List<Product> removedProducts = products.remove(name);
        
        if (removedProducts != null && !removedProducts.isEmpty()) {
            for (Product product : removedProducts) {
                System.out.println("Удален товар: " + product.getName());
            }
        } else {
            System.out.println("Товар '" + name + "' не найден в корзине");
            removedProducts = new ArrayList<>();
        }
        
        return removedProducts;
    }

    // Метод получения общей стоимости корзины
    public int getTotalCost() {
        return products.values().stream()
                .flatMap(java.util.Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }



    // Метод получения количества товаров
public int getProductCount() {
    return (int) products.values().stream()
            .flatMap(java.util.Collection::stream)
            .count();
}

// Метод подсчета специальных товаров
private long getSpecialCount() {
    return products.values().stream()
            .flatMap(java.util.Collection::stream)
            .filter(Product::isSpecial)
            .count();
}

public int getSpecialProductCount() {
    return (int) getSpecialCount();
}

// Метод печати содержимого корзины (обновленный)
public void printBasketContents() {
    if (products.isEmpty()) {
        System.out.println("в корзине пусто");
        return;
    }

    System.out.println("=== Содержимое корзины ===");
    products.values().stream()
            .flatMap(java.util.Collection::stream)
            .forEach(System.out::println);

    System.out.println("Итого: " + getTotalCost());
    System.out.println("Специальных товаров: " + getSpecialProductCount());
}

    // Метод проверки продукта в корзине по имени
    public boolean containsProductByName(String productName) {
        return products.containsKey(productName);
    }

// Метод получения самого дорогого товара
public Product getMostExpensiveProduct() {
    return products.values().stream()
            .flatMap(java.util.Collection::stream)
            .max(java.util.Comparator.comparing(Product::getPrice))
            .orElse(null);
}

// Метод сортировки товаров по цене
public void sortProductsByPrice() {
    // Собираем все продукты из мапы и сортируем их
    List<Product> sortedProducts = products.values().stream()
            .flatMap(java.util.Collection::stream)
            .sorted(java.util.Comparator.comparing(Product::getPrice))
            .toList();
    
    // Очищаем текущую мапу
    products.clear();
    
    // Добавляем отсортированные продукты обратно
    sortedProducts.forEach(product -> 
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product)
    );
    
    System.out.println("Товары отсортированы по цене");
}
}