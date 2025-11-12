package ru.netology.model;

import ru.netology.core.utils.Constants;

public class Product {
    private final String id;
    private final String name;
    private final double price;
    private final String manufacturer;
    private final String category;
    private double rating;
    private int ratingCount;

    public Product(String id, String name, double price, String manufacturer, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.manufacturer = manufacturer;
        this.category = category;
        this.rating = 0.0;
        this.ratingCount = 0;
    }

    public void addRating(int newRating) {
        if (newRating < Constants.MIN_RATING || newRating > Constants.MAX_RATING) {
            throw new IllegalArgumentException("Рейтинг должен быть от " + Constants.MIN_RATING + " до " + Constants.MAX_RATING);
        }
        rating = (rating * ratingCount + newRating) / (ratingCount + 1);
        ratingCount++;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %.2f %s (Производитель: %s, Рейтинг: %.1f)",
                id, name, price, Constants.CURRENCY, manufacturer, rating);
    }
}
