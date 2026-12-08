package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidEmailAddressException;

public record EmailAddress(String value) {
    public EmailAddress {
        validateRequired(value);
        validateFormat(value);
    }
    private static void validateRequired(String value) {

        if(value == null || value.isBlank()) {
            throw new InvalidEmailAddressException();
        }

    }

    private static void validateFormat(String value) {
        if(Character.isUpperCase(value.codePointAt(0))) {
            throw new InvalidEmailAddressException();
        }
    }

}
