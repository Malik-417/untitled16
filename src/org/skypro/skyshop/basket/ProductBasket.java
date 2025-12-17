package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;
import java.util.Arrays;

public class ProductBasket {
    private static final int BASKET_CAPACITY = 10;
    private final Product[] products;
    private int productCount;

    public ProductBasket() {
        this.products = new Product[BASKET_CAPACITY];
        this.productCount = 0;
    }

    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        if (productCount >= BASKET_CAPACITY) {
            System.out.println("Невозможно добавить продукт. Корзина полна.");
            return;
        }

        products[productCount] = product;
        productCount++;
        System.out.println("Добавлен товар: " + product.getName());
    }

    // Метод удаления продукта по имени
    public boolean removeProductByName(String productName) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getName().equalsIgnoreCase(productName)) {
                // Сдвигаем все элементы после удаленного
                for (int j = i; j < productCount - 1; j++) {
                    products[j] = products[j + 1];
                }
                products[productCount - 1] = null;
                productCount--;
                System.out.println("Удален товар: " + productName);
                return true;
            }
        }
        System.out.println("Товар '" + productName + "' не найден в корзине");
        return false;
    }

    // Метод получения общей стоимости корзины
    public int getTotalCost() {
        int total = 0;
        for (int i = 0; i < productCount; i++) {
            total += products[i].getPrice();
        }
        return total;
    }

    // Метод получения количества товаров
    public int getProductCount() {
        return productCount;
    }

    // Метод подсчета специальных товаров
    public int getSpecialProductCount() {
        int count = 0;
        for (int i = 0; i < productCount; i++) {
            if (products[i].isSpecial()) {
                count++;
            }
        }
        return count;
    }

    // Метод печати содержимого корзины (обновленный)
    public void printBasketContents() {
        if (productCount == 0) {
            System.out.println("в корзине пусто");
            return;
        }

        System.out.println("=== Содержимое корзины ===");
        for (int i = 0; i < productCount; i++) {
            System.out.println(products[i].toString());
        }

        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + getSpecialProductCount());
    }

    // Метод проверки продукта в корзине по имени
    public boolean containsProductByName(String productName) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    // Метод очистки корзины
    public void clearBasket() {
        for (int i = 0; i < BASKET_CAPACITY; i++) {
            products[i] = null;
        }
        productCount = 0;
        System.out.println("Корзина очищена");
    }

    // Метод получения самого дорогого товара
    public Product getMostExpensiveProduct() {
        if (productCount == 0) {
            return null;
        }

        Product mostExpensive = products[0];
        for (int i = 1; i < productCount; i++) {
            if (products[i].getPrice() > mostExpensive.getPrice()) {
                mostExpensive = products[i];
            }
        }
        return mostExpensive;
    }

    // Метод сортировки товаров по цене
    public void sortProductsByPrice() {
        // Создаем временный массив для сортировки
        Product[] temp = new Product[productCount];
        for (int i = 0; i < productCount; i++) {
            temp[i] = products[i];
        }

        // Сортировка пузырьком
        for (int i = 0; i < productCount - 1; i++) {
            for (int j = 0; j < productCount - i - 1; j++) {
                if (temp[j].getPrice() > temp[j + 1].getPrice()) {
                    Product swap = temp[j];
                    temp[j] = temp[j + 1];
                    temp[j + 1] = swap;
                }
            }
        }

        // Копируем отсортированный массив обратно
        for (int i = 0; i < productCount; i++) {
            products[i] = temp[i];
        }
        System.out.println("Товары отсортированы по цене");
    }
}