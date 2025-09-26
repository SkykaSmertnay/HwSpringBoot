package org.skypro.skyshop.hwspringboot.searchEngine;

import org.skypro.skyshop.hwspringboot.model.search.Searchable;

import java.util.UUID;

public class SearchResult {
    private final UUID id;
    private final String name;
    private final String contentType;

    public SearchResult(UUID id, String name, String contentType) {
        this.id = id;
        this.name = name;
        this.contentType = contentType;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContentType() {
        return contentType;
    }

    public static SearchResult fromSearchable(Searchable smth) {

        return new SearchResult(smth.getId(),smth.getSearchedName(),smth.searchedContent());
    }

}
