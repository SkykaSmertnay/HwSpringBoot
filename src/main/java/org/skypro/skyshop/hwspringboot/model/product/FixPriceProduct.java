package org.skypro.skyshop.hwspringboot.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private final static int FIX_PRICE = 100;
    public FixPriceProduct(UUID id, String name) {
        super(name,id );
    }

    @Override
    public int getPrice() {
        return FIX_PRICE;
    }

    @Override
    public String toString() {
        return getName() + ": " + "Фиксированная цена " + FIX_PRICE  ;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

}
