package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductBasket {
    private final List<Product> products;

    public ProductBasket() {
        this.products = new ArrayList<>();
    }


    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Нельзя добавить null продукт");
            return;
        }
        products.add(product);
        System.out.println("Добавлен товар: " + product.getName());
    }

    // Метод удаления продукта по имени
    public List<Product> removeProductByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Нельзя удалить продукт с пустым именем");
            return new ArrayList<>();
        }
        
        List<Product> removedProducts = new ArrayList<>();
        Iterator<Product> iterator = products.iterator();
        
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)) {
                removedProducts.add(product);
                iterator.remove();
                System.out.println("Удален товар: " + product.getName());
            }
        }
        
        if (removedProducts.isEmpty()) {
            System.out.println("Товар '" + name + "' не найден в корзине");
        }
        
        return removedProducts;
    }

    // Метод получения общей стоимости корзины
    public int getTotalCost() {
        int total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }



    // Метод получения количества товаров
public int getProductCount() {
    return products.size();
}

// Метод подсчета специальных товаров
public int getSpecialProductCount() {
    int count = 0;
    for (Product product : products) {
        if (product.isSpecial()) {
            count++;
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
    for (Product product : products) {
        System.out.println(product.toString());
    }

    System.out.println("Итого: " + getTotalCost());
    System.out.println("Специальных товаров: " + getSpecialProductCount());
}

    // Метод проверки продукта в корзине по имени
    public boolean containsProductByName(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

// Метод получения самого дорогого товара
public Product getMostExpensiveProduct() {
    if (products.isEmpty()) {
        return null;
    }

    Product mostExpensive = products.get(0);
    for (int i = 1; i < products.size(); i++) {
        if (products.get(i).getPrice() > mostExpensive.getPrice()) {
            mostExpensive = products.get(i);
        }
    }
    return mostExpensive;
}

// Метод сортировки товаров по цене
public void sortProductsByPrice() {
    // Создаем временный список для сортировки
    List<Product> temp = new ArrayList<>(products);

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

    // Копируем отсортированный список обратно
    for (int i = 0; i < products.size(); i++) {
        products.set(i, temp.get(i));
    }
    System.out.println("Товары отсортированы по цене");
}
}