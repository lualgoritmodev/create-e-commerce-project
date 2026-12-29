package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception;

public class BlockedCustomerException extends RuntimeException {

    public BlockedCustomerException() {
        super("Customer is already blocked");
    }

}
