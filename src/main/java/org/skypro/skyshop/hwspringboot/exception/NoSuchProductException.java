package org.skypro.skyshop.hwspringboot.exception;

import java.util.UUID;

public class NoSuchProductException extends RuntimeException {

    public NoSuchProductException(UUID id) {
        super("Продукт с ID " + id + " не найден");
    }

    public NoSuchProductException(String message) {
        super(message);
    }
}
