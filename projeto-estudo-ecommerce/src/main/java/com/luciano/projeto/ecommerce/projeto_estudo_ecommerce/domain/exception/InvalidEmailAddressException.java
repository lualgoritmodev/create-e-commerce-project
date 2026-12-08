package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception;

public class InvalidEmailAddressException extends RuntimeException {
    public InvalidEmailAddressException() {
        super("E-mail is Invalid!");
    }
}
