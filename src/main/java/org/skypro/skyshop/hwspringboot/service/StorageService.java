package org.skypro.skyshop.hwspringboot.service;


import org.skypro.skyshop.hwspringboot.model.article.Article;
import org.skypro.skyshop.hwspringboot.model.product.DiscountedProduct;
import org.skypro.skyshop.hwspringboot.model.product.FixPriceProduct;
import org.skypro.skyshop.hwspringboot.model.product.Product;
import org.skypro.skyshop.hwspringboot.model.product.SimpleProduct;
import org.skypro.skyshop.hwspringboot.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article>articles;
    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        initTestData();
    }
    public Collection<Product> getAllProducts() {
        return products.values();
    }
    public Collection<Article> getAllArticles() {
        return articles.values();
    }
    public Collection<Searchable> getAllSearchables() {
        List<Searchable> result = new ArrayList<>();
        result.addAll(products.values());
        result.addAll(articles.values());
        return result;
    }

    private void initTestData() {
        Article article1 = new Article(UUID.randomUUID(),"Article1","Text1");
        SimpleProduct beer = new SimpleProduct(UUID.randomUUID(),"пиво",70);
        SimpleProduct chips = new SimpleProduct(UUID.randomUUID(),"чипсы",50);
        SimpleProduct water = new SimpleProduct(UUID.randomUUID(),"вода",20);
        SimpleProduct water2 = new SimpleProduct(UUID.randomUUID(),"вода газированная",25);
        SimpleProduct water3 = new SimpleProduct(UUID.randomUUID(),"вода с газом",25);
        SimpleProduct chicken = new SimpleProduct(UUID.randomUUID(),"курица",250);
        SimpleProduct cola = new SimpleProduct(UUID.randomUUID(),"кола",150);
        DiscountedProduct mead = new DiscountedProduct(UUID.randomUUID(),"медовуха",100,20);
        DiscountedProduct tea = new DiscountedProduct(UUID.randomUUID(),"чай",250,15);
        FixPriceProduct eggs = new FixPriceProduct(UUID.randomUUID(),"яйца");
        Article article2 = new Article(UUID.randomUUID(),"Article2","Text2");

        products.put(beer.getId(), beer);
        products.put(chips.getId(), chips);
        products.put(water.getId(), water);
        products.put(chips.getId(), chips);
        products.put(chicken.getId(), chicken);
        products.put(cola.getId(), cola);
        products.put(mead.getId(), beer);
        products.put(eggs.getId(), eggs);
        products.put(tea.getId(), tea);
        products.put(water2.getId(), water2);


        articles.put(article1.getId(), article1);
        articles.put(article2.getId(), article2);
    }


    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}
