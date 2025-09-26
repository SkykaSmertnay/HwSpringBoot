package org.skypro.skyshop.hwspringboot.model.search;

import java.util.UUID;

public interface Searchable {
    String searchTerm();
    String searchedContent();
    String getSearchedName();
    UUID getId();


    default String getStringRepresentation() {
        return "Имя объекта " + " Тип объекта";
    }
}
