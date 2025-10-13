package org.skypro.skyshop.hwspringboot.service;

import org.skypro.skyshop.hwspringboot.exception.NoSuchProductException;
import org.skypro.skyshop.hwspringboot.model.basket.BasketItem;
import org.skypro.skyshop.hwspringboot.model.basket.ProductBasket;
import org.skypro.skyshop.hwspringboot.model.basket.UserBasket;
import org.skypro.skyshop.hwspringboot.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BasketService {

    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    /**
     * Добавление продукта по id в корзину.
     * Проверяет, есть ли продукт в StorageService.
     * Если нет — выбрасывает IllegalArgumentException.
     */
    public void addProduct(UUID id) {
        Optional<Product> product = storageService.getProductById(id);

        if (product.isEmpty()) {
            throw new NoSuchProductException(id);
        }

        productBasket.addProduct(id);
    }

    /**
     * Возвращает корзину пользователя в виде объекта UserBasket.
     */
    public UserBasket getUserBasket() {
        return new UserBasket(
                productBasket.getProducts().entrySet().stream()
                        .map(entry -> new BasketItem(
                                storageService.getProductById(entry.getKey())
                                        .orElseThrow(() -> new IllegalArgumentException("Продукт не найден: " + entry.getKey())),
                                entry.getValue()))
                        .collect(Collectors.toList())
        );
    }
}
