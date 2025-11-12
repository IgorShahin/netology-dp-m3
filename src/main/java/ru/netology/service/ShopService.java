package ru.netology.service;

import ru.netology.core.enums.OrderStatus;
import ru.netology.model.Order;
import ru.netology.model.Product;
import ru.netology.model.ShoppingCart;
import ru.netology.repository.ProductCatalog;
import ru.netology.service.order_tracker.impl.OrderTracker;
import ru.netology.service.recommendation.intf.IRecommendationService;

import java.util.List;
import java.util.UUID;

public class ShopService {
    private final ProductCatalog catalog;
    private final ProductFilter filter;
    private final IRecommendationService recommendationService;
    private final OrderTracker orderTracker;

    public ShopService(ProductCatalog catalog, ProductFilter filter,
                       IRecommendationService recommendationService, OrderTracker orderTracker) {
        this.catalog = catalog;
        this.filter = filter;
        this.recommendationService = recommendationService;
        this.orderTracker = orderTracker;
    }

    public List<Product> getAllProducts() {
        return catalog.getAllProducts();
    }

    public Product getProductById(String id) {
        return catalog.findProductById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return filter.filterByKeyword(catalog.getAllProducts(), keyword);
    }

    public List<Product> filterByPrice(double minPrice, double maxPrice) {
        return filter.filterByPriceRange(catalog.getAllProducts(), minPrice, maxPrice);
    }

    public List<Product> filterByManufacturer(String manufacturer) {
        return filter.filterByManufacturer(catalog.getAllProducts(), manufacturer);
    }

    public List<Product> getRecommendations(ShoppingCart cart) {
        return recommendationService.recommend(catalog.getAllProducts(), cart);
    }

    public Order createOrder(ShoppingCart cart) {
        if (cart.isEmpty()) {
            throw new IllegalStateException("Корзина пуста");
        }
        String orderId = UUID.randomUUID().toString().substring(0, 8);
        Order order = new Order(orderId, new ShoppingCart());
        for (Product product : cart.getProducts()) {
            order.getCart().addProduct(product);
        }
        orderTracker.addOrder(order);
        return order;
    }

    public void updateOrderStatus(String orderId, OrderStatus status) {
        Order order = orderTracker.getOrder(orderId);
        if (order != null) {
            orderTracker.updateOrderStatus(order, status);
        }
    }

    public String trackOrder(String orderId) {
        return orderTracker.trackOrder(orderId);
    }

    public void rateProduct(String productId, int rating) {
        Product product = catalog.findProductById(productId);
        if (product != null) {
            product.addRating(rating);
        }
    }
}
