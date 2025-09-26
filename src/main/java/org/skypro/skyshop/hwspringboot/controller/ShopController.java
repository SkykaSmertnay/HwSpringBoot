package org.skypro.skyshop.hwspringboot.controller;

import org.skypro.skyshop.hwspringboot.marketService.SearchService;
import org.skypro.skyshop.hwspringboot.marketService.StorageService;
import org.skypro.skyshop.hwspringboot.model.article.Article;
import org.skypro.skyshop.hwspringboot.model.product.Product;
import org.skypro.skyshop.hwspringboot.searchEngine.SearchResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/myservice")
public class ShopController {
    private final SearchService searchService;
    private final StorageService storageService;
    public ShopController(SearchService searchService, StorageService storageService) {
        this.searchService = searchService;
        this.storageService = storageService;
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
    public List<SearchResult> search(String pattern){
        return searchService.search(pattern);
    }

}
