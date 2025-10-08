package org.skypro.skyshop.hwspringboot.searchengine;

import org.skypro.skyshop.hwspringboot.model.search.Searchable;

import java.util.UUID;

public class SearchResult {
    private final String id;
    private final String name;
    private final String contentType;

    private SearchResult(UUID id, String name, String contentType) {
        this.id = id.toString();
        this.name = name;
        this.contentType = contentType;
    }

    public String getId() {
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
