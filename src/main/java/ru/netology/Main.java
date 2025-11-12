package ru.netology;

import ru.netology.model.Product;
import ru.netology.repository.ProductCatalog;
import ru.netology.service.ProductFilter;
import ru.netology.service.ShopService;
import ru.netology.service.order_tracker.impl.OrderTracker;
import ru.netology.service.recommendation.impl.RecommendationService;
import ru.netology.service.recommendation.intf.IRecommendationService;
import ru.netology.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        ProductCatalog catalog = initializeCatalog();
        ProductFilter filter = new ProductFilter();
        IRecommendationService recommendationService = new RecommendationService();
        OrderTracker orderTracker = new OrderTracker();

        ShopService shopService = new ShopService(catalog, filter, recommendationService, orderTracker);
        ConsoleUI ui = new ConsoleUI(shopService);

        ui.start();
    }

    private static ProductCatalog initializeCatalog() {
        ProductCatalog catalog = new ProductCatalog();

        catalog.addProduct(new Product("1", "iPhone 15 Pro", 89990.0, "Apple", "Смартфоны"));
        catalog.addProduct(new Product("2", "Samsung Galaxy S24", 74990.0, "Samsung", "Смартфоны"));
        catalog.addProduct(new Product("3", "MacBook Pro 14", 169990.0, "Apple", "Ноутбуки"));
        catalog.addProduct(new Product("4", "Dell XPS 15", 129990.0, "Dell", "Ноутбуки"));
        catalog.addProduct(new Product("5", "AirPods Pro", 19990.0, "Apple", "Наушники"));
        catalog.addProduct(new Product("6", "Sony WH-1000XM5", 24990.0, "Sony", "Наушники"));
        catalog.addProduct(new Product("7", "iPad Air", 54990.0, "Apple", "Планшеты"));
        catalog.addProduct(new Product("8", "Samsung Galaxy Tab S9", 49990.0, "Samsung", "Планшеты"));

        catalog.getAllProducts().get(0).addRating(5);
        catalog.getAllProducts().get(0).addRating(5);
        catalog.getAllProducts().get(1).addRating(4);
        catalog.getAllProducts().get(2).addRating(5);
        catalog.getAllProducts().get(5).addRating(5);

        return catalog;
    }
}