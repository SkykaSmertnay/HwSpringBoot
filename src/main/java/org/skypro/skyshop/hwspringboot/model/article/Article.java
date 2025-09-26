package org.skypro.skyshop.hwspringboot.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.hwspringboot.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public final class Article implements Searchable {
    private String name;
    private String text;
    private final UUID id;

    public Article(UUID id, String name, String text ) {
        this.name = name;
        this.text = text;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getText() {
        return text;
    }




    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(name, article.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return name + "\n" + text ;
    }
    @JsonIgnore
    @Override
    public String searchTerm() {
        return toString();
    }
    @JsonIgnore
    @Override
    public String searchedContent() {
        return "ARTICLE";
    }

    @Override
    public String getSearchedName() {
        return name;
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public String getStringRepresentation() {
        return toString() + "ARTICLE";
    }



}
