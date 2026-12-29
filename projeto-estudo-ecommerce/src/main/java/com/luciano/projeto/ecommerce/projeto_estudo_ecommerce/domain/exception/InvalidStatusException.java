package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception;

public class InvalidStatusException extends RuntimeException {
    public InvalidStatusException(String msg) {
        super(msg);
    }
}
