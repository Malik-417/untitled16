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
        int total = 0;
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }
        return total;
    }



    // Метод получения количества товаров
public int getProductCount() {
    int count = 0;
    for (List<Product> productList : products.values()) {
        count += productList.size();
    }
    return count;
}

// Метод подсчета специальных товаров
public int getSpecialProductCount() {
    int count = 0;
    for (List<Product> productList : products.values()) {
        for (Product product : productList) {
            if (product.isSpecial()) {
                count++;
            }
        }
    }
    return count;
}

// Метод печати содержимого корзины (обновленный)
public void printBasketContents() {
    if (products.isEmpty()) {
        System.out.println("в корзине пусто");
        return;
    }

    System.out.println("=== Содержимое корзины ===");
    for (List<Product> productList : products.values()) {
        for (Product product : productList) {
            System.out.println(product.toString());
        }
    }

    System.out.println("Итого: " + getTotalCost());
    System.out.println("Специальных товаров: " + getSpecialProductCount());
}

    // Метод проверки продукта в корзине по имени
    public boolean containsProductByName(String productName) {
        return products.containsKey(productName);
    }

// Метод получения самого дорогого товара
public Product getMostExpensiveProduct() {
    if (products.isEmpty()) {
        return null;
    }

    Product mostExpensive = null;
    
    for (List<Product> productList : products.values()) {
        for (Product product : productList) {
            if (mostExpensive == null || product.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = product;
            }
        }
    }
    return mostExpensive;
}

// Метод сортировки товаров по цене
public void sortProductsByPrice() {
    // Создаем временный список для сортировки
    List<Product> temp = new ArrayList<>();
    
    // Собираем все продукты из мапы
    for (List<Product> productList : products.values()) {
        temp.addAll(productList);
    }

    // Сортировка пузырьком
    for (int i = 0; i < temp.size() - 1; i++) {
        for (int j = 0; j < temp.size() - i - 1; j++) {
            if (temp.get(j).getPrice() > temp.get(j + 1).getPrice()) {
                Product swap = temp.get(j);
                temp.set(j, temp.get(j + 1));
                temp.set(j + 1, swap);
            }
        }
    }
    
    // Очищаем текущую мапу
    products.clear();
    
    // Добавляем отсортированные продукты обратно
    for (Product product : temp) {
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }
    
    System.out.println("Товары отсортированы по цене");
}
}