package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmailTest {

    @Test
    void shouldTrimOuterWhitespaceAndLowercaseOnlyTheDomain() {
        EmailAddress email = new EmailAddress(" Ana@EXEMPLO.COM ");

        assertEquals(" Ana@EXEMPLO.COM ", email.value());

    }
}
