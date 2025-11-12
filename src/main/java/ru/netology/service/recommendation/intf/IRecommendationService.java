package ru.netology.service.recommendation.intf;

import ru.netology.model.Product;
import ru.netology.model.ShoppingCart;

import java.util.List;

public interface IRecommendationService {
    List<Product> recommend(List<Product> allProducts, ShoppingCart cart);
}
