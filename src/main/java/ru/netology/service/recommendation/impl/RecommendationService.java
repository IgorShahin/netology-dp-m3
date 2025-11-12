package ru.netology.service.recommendation.impl;

import ru.netology.core.utils.Constants;
import ru.netology.model.Product;
import ru.netology.model.ShoppingCart;
import ru.netology.service.recommendation.intf.IRecommendationService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RecommendationService implements IRecommendationService {
    @Override
    public List<Product> recommend(List<Product> allProducts, ShoppingCart cart) {
        if (cart.isEmpty()) {
            return allProducts.stream()
                    .sorted((p1, p2) -> Double.compare(p2.getRating(), p1.getRating()))
                    .limit(Constants.RECOMMENDED_PRODUCTS_COUNT)
                    .collect(Collectors.toList());
        }

        String mostCommonCategory = cart.getProducts().stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");

        return allProducts.stream()
                .filter(p -> p.getCategory().equals(mostCommonCategory))
                .filter(p -> cart.getProducts().stream().noneMatch(cp -> cp.getId().equals(p.getId())))
                .sorted((p1, p2) -> Double.compare(p2.getRating(), p1.getRating()))
                .limit(Constants.RECOMMENDED_PRODUCTS_COUNT)
                .collect(Collectors.toList());
    }
}
