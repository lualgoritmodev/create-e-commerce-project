package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidEmailAddressException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmailTest {

    @Test
    void shouldspaceAndLowercaseOnlyTheDomain() {
        EmailAddress email = new EmailAddress("anaSilva@EXEMPLO.COM");

        assertEquals("anaSilva@exemplo.com", email.value());

    }

    @Test
    void shouldRejectEmailWithInternalWhitespace() {
        assertThrows(
                InvalidEmailAddressException.class,
                () -> new EmailAddress("anasilva@exemplo.com   ")
        );
    }

    @Test
    void shouldRejectEmailWithLeadingWhitespace() {

        assertThrows(InvalidEmailAddressException.class,
                () -> new EmailAddress(" anaSilva@exemplo.com"));

    }

    @Test
    void shouldRejectEmailWithTrailingWhitespace() {

        assertThrows(InvalidEmailAddressException.class,
                () -> new EmailAddress("anaSilva @exemplo.com"));
    }

    @Test
    void shouldRejectEmailWithMultipleAtSigns() {
        assertThrows(InvalidEmailAddressException.class,
                () -> new EmailAddress("ana@@exemplo.com"));
    }

    @Test
    void shouldRejectEmailWithoutLocalPart() {
        assertThrows(
                InvalidEmailAddressException.class,
                () -> new EmailAddress("@exemplo.com")
        );
    }

}
