package ru.netology.ui;

import ru.netology.core.utils.Constants;
import ru.netology.model.Order;
import ru.netology.model.Product;
import ru.netology.model.ShoppingCart;
import ru.netology.service.ShopService;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final ShopService shopService;
    private final Scanner scanner;
    private final ShoppingCart cart;

    public ConsoleUI(ShopService shopService) {
        this.shopService = shopService;
        this.scanner = new Scanner(System.in);
        this.cart = new ShoppingCart();
    }

    public void start() {
        System.out.println("=== Добро пожаловать в интернет-магазин! ===");

        boolean running = true;
        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showAllProducts();
                    break;
                case "2":
                    searchProducts();
                    break;
                case "3":
                    filterByPrice();
                    break;
                case "4":
                    filterByManufacturer();
                    break;
                case "5":
                    addToCart();
                    break;
                case "6":
                    viewCart();
                    break;
                case "7":
                    removeFromCart();
                    break;
                case "8":
                    createOrder();
                    break;
                case "9":
                    trackOrder();
                    break;
                case "10":
                    rateProduct();
                    break;
                case "11":
                    showRecommendations();
                    break;
                case "0":
                    running = false;
                    System.out.println("Спасибо за покупки! До свидания!");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
            System.out.println();
        }
    }

    private void showMenu() {
        System.out.println("\n--- МЕНЮ ---");
        System.out.println("1. Показать все товары");
        System.out.println("2. Поиск товаров по ключевому слову");
        System.out.println("3. Фильтр по цене");
        System.out.println("4. Фильтр по производителю");
        System.out.println("5. Добавить товар в корзину");
        System.out.println("6. Просмотр корзины");
        System.out.println("7. Удалить товар из корзины");
        System.out.println("8. Оформить заказ");
        System.out.println("9. Отследить заказ");
        System.out.println("10. Оценить товар");
        System.out.println("11. Рекомендации");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }

    private void showAllProducts() {
        List<Product> products = shopService.getAllProducts();
        displayProducts(products);
    }

    private void searchProducts() {
        System.out.print("Введите ключевое слово для поиска: ");
        String keyword = scanner.nextLine().trim();
        List<Product> products = shopService.searchProducts(keyword);
        displayProducts(products);
    }

    private void filterByPrice() {
        System.out.print("Введите минимальную цену: ");
        double minPrice = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Введите максимальную цену: ");
        double maxPrice = Double.parseDouble(scanner.nextLine().trim());
        List<Product> products = shopService.filterByPrice(minPrice, maxPrice);
        displayProducts(products);
    }

    private void filterByManufacturer() {
        System.out.print("Введите производителя: ");
        String manufacturer = scanner.nextLine().trim();
        List<Product> products = shopService.filterByManufacturer(manufacturer);
        displayProducts(products);
    }

    private void addToCart() {
        System.out.print("Введите ID товара: ");
        String productId = scanner.nextLine().trim();
        Product product = shopService.getProductById(productId);
        if (product != null) {
            cart.addProduct(product);
            System.out.println("Товар добавлен в корзину: " + product.getName());
        } else {
            System.out.println("Товар не найден");
        }
    }

    private void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }
        System.out.println("=== Ваша корзина ===");
        for (Product product : cart.getProducts()) {
            System.out.println(product);
        }
        System.out.printf("Итого: %.2f %s\n", cart.getTotalPrice(), Constants.CURRENCY);
    }

    private void removeFromCart() {
        System.out.print("Введите ID товара для удаления: ");
        String productId = scanner.nextLine().trim();
        cart.removeProduct(productId);
        System.out.println("Товар удалён из корзины");
    }

    private void createOrder() {
        try {
            Order order = shopService.createOrder(cart);
            System.out.println("Заказ успешно создан!");
            System.out.println(order);
            cart.clear();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void trackOrder() {
        System.out.print("Введите номер заказа: ");
        String orderId = scanner.nextLine().trim();
        String status = shopService.trackOrder(orderId);
        System.out.println(status);
    }

    private void rateProduct() {
        System.out.print("Введите ID товара: ");
        String productId = scanner.nextLine().trim();
        System.out.print("Введите оценку (1-5): ");
        try {
            int rating = Integer.parseInt(scanner.nextLine().trim());
            shopService.rateProduct(productId, rating);
            System.out.println("Спасибо за вашу оценку!");
        } catch (NumberFormatException e) {
            System.out.println("Неверный формат оценки");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showRecommendations() {
        List<Product> recommendations = shopService.getRecommendations(cart);
        if (recommendations.isEmpty()) {
            System.out.println("Нет рекомендаций");
        } else {
            System.out.println("=== Рекомендуемые товары ===");
            displayProducts(recommendations);
        }
    }

    private void displayProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Товары не найдены");
        } else {
            System.out.println("=== Товары ===");
            for (Product product : products) {
                System.out.println(product);
            }
        }
    }
}
