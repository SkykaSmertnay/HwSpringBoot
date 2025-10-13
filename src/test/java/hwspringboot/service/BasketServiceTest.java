package hwspringboot.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.skyshop.hwspringboot.exception.NoSuchProductException;
import org.skypro.skyshop.hwspringboot.model.basket.ProductBasket;
import org.skypro.skyshop.hwspringboot.model.product.Product;
import org.skypro.skyshop.hwspringboot.model.product.SimpleProduct;
import org.skypro.skyshop.hwspringboot.service.BasketService;
import org.skypro.skyshop.hwspringboot.service.StorageService;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BasketServiceTest {

    private ProductBasket productBasket;
    private StorageService storageService;
    private BasketService basketService;

    private UUID existingId;
    private UUID missingId;
    private Product product;

    @BeforeEach
    void setUp() {
        productBasket = mock(ProductBasket.class);
        storageService = mock(StorageService.class);
        basketService = new BasketService(productBasket, storageService);

        existingId = UUID.randomUUID();
        missingId = UUID.randomUUID();
        product = new SimpleProduct(existingId, "Apple", 50);


        when(storageService.getProductById(existingId)).thenReturn(Optional.of(product));

        when(storageService.getProductById(missingId)).thenReturn(Optional.empty());
    }

    @Test
    void testAddProductThrowsExceptionIfProductNotFound() {
        assertThrows(NoSuchProductException.class, () -> basketService.addProduct(missingId));
    }
    @Test
    void testAddProductCallsBasketAddWhenProductExists() {
        basketService.addProduct(existingId);
        verify(productBasket, times(1)).addProduct(existingId);
    }
    @Test
    void testUserBasketIsEmpty() {
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());
        var userBasket = basketService.getUserBasket();
        assertTrue(userBasket.getItems().isEmpty());
        assertEquals(0, userBasket.getTotal());
    }
    @Test
    void testUserBasketHasProducts() {
        // Корзина содержит один товар
        when(productBasket.getProducts()).thenReturn(Map.of(existingId, 2));
        when(storageService.getProductById(existingId)).thenReturn(Optional.of(product));
        var userBasket = basketService.getUserBasket();
        assertEquals(1, userBasket.getItems().size());
        assertEquals(100, userBasket.getTotal());
        assertEquals("Apple", userBasket.getItems().get(0).getProduct().getName());
    }
}

