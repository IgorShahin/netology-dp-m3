package ru.netology.service;

import ru.netology.model.Product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductFilter {
    public List<Product> filterByKeyword(List<Product> products, String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerKeyword) ||
                        p.getManufacturer().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    public List<Product> filterByPriceRange(List<Product> products, double minPrice, double maxPrice) {
        return products.stream()
                .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Product> filterByManufacturer(List<Product> products, String manufacturer) {
        return products.stream()
                .filter(p -> p.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    public List<Product> filterByCategory(List<Product> products, String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
}
