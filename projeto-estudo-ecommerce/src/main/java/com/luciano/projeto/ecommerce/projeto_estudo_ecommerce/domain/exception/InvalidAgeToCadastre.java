package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception;

public class InvalidAgeToCadastre extends RuntimeException {
    public InvalidAgeToCadastre() {
        super("Customer must be at least 18 years old");
    }

}
