package org.skypro.skyshop.hwspringboot.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.hwspringboot.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    protected String name;
    private final UUID id;


    public Product(String name, UUID id){
        this.id = id;
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException();
        }

    }

    public String getName() {
        return name;
    }

    public abstract int getPrice();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return name;
    }


    public abstract boolean isSpecial();
    @JsonIgnore
    @Override
    public String searchTerm() {
        return name;
    }
    @JsonIgnore
    @Override
    public String searchedContent() {
        return "PRODUCT";
    }

    @Override
    public String getSearchedName() {
        return name;
    }
    @Override
    public UUID getId() {
        return this.id;
    }



}
