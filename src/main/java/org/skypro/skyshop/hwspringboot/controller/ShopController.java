package org.skypro.skyshop.hwspringboot.controller;

import org.skypro.skyshop.hwspringboot.model.basket.UserBasket;
import org.skypro.skyshop.hwspringboot.service.BasketService;
import org.skypro.skyshop.hwspringboot.service.SearchService;
import org.skypro.skyshop.hwspringboot.service.StorageService;
import org.skypro.skyshop.hwspringboot.model.article.Article;
import org.skypro.skyshop.hwspringboot.model.product.Product;
import org.skypro.skyshop.hwspringboot.searchengine.SearchResult;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
@RequestMapping("/shop")
@RestController
public class ShopController {
    private final SearchService searchService;
    private final StorageService storageService;
    private final BasketService basketService;
    public ShopController(SearchService searchService, StorageService storageService, BasketService basketService) {
        this.searchService = searchService;
        this.storageService = storageService;
        this.basketService = basketService;
    }
    @GetMapping("/products")
    public Collection<Product> getAllProducts() {
        return storageService.getAllProducts();
    }
    @GetMapping("/articles")
    public Collection<Article> getAllArticles() {
        return storageService.getAllArticles();
    }
    @GetMapping("/search")
    public List<SearchResult> search(@RequestParam String pattern){
        return searchService.search(pattern);
    }
    @GetMapping("/basket/{id}")
    public String addProduct(@PathVariable("id") UUID id) {
        basketService.addProduct(id);
        return "Продукт успешно добавлен";
    }

    @GetMapping("/basket")
    public UserBasket getUserBasket() {
        return basketService.getUserBasket();
    }

}
