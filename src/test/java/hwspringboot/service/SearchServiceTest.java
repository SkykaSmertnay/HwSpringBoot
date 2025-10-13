package hwspringboot.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.skypro.skyshop.hwspringboot.model.search.Searchable;
import org.skypro.skyshop.hwspringboot.searchengine.SearchResult;
import org.skypro.skyshop.hwspringboot.service.SearchService;
import org.skypro.skyshop.hwspringboot.service.StorageService;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SearchServiceTest {

    private StorageService storageService;
    private SearchService searchService;

    @BeforeEach
    void setUp() {
        storageService = mock(StorageService.class);
        searchService = new SearchService(storageService);
    }
    @Test
    void testNoObjectsInStorage() {
        when(storageService.getAllSearchables()).thenReturn(Collections.emptyList());
        List<SearchResult> results = searchService.search("test");
        assertTrue(results.isEmpty(), "Результат должен быть пустым, если объектов нет");
    }
    @Test
    void testNoMatchingObjects() {
        Searchable item1 = mock(Searchable.class);
        when(item1.getSearchedName()).thenReturn("apple");
        when(storageService.getAllSearchables()).thenReturn(List.of(item1));
        List<org.skypro.skyshop.hwspringboot.searchengine.SearchResult> results = searchService.search("banana");
        assertTrue(results.isEmpty(), "Результат должен быть пустым, если нет совпадений");
    }

    @Test
    void testMatchingObjectsExist() {
        Searchable item1 = mock(Searchable.class);

        when(item1.getId()).thenReturn(UUID.randomUUID());
        when(item1.getSearchedName()).thenReturn("apple pie");

        when(storageService.getAllSearchables()).thenReturn(List.of(item1));

        List<SearchResult> results = searchService.search("apple");

        assertEquals(1, results.size(), "Должен быть найден один объект");
        assertTrue(results.get(0).getName().contains("apple"), "Название найденного объекта должно содержать искомый текст");
    }
}
