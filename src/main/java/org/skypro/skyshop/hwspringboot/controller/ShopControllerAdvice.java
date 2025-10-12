package org.skypro.skyshop.hwspringboot.controller;

import org.skypro.skyshop.hwspringboot.exception.NoSuchProductException;
import org.skypro.skyshop.hwspringboot.exception.ShopError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ShopControllerAdvice {

    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<String> handleNoSuchProduct(NoSuchProductException e) {
        return ResponseEntity.status(404).body(e.getMessage());

    }
}
