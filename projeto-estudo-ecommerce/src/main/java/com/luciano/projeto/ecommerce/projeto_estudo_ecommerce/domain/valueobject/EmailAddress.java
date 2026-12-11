package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidEmailAddressException;

import java.util.Locale;

public record EmailAddress(String value) {

    public EmailAddress {
        validateRequired(value);
        validateFormat(value);
        value = normalizeDomain(value);
    }

    private static void validateRequired(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidEmailAddressException();
        }
    }

    private static void validateFormat(String value) {

        int at = value.indexOf('@');
        boolean invalidSeparator =
                at <= 0 || at == value.length() - 1 || at != value.lastIndexOf('@');
        boolean startsWithUppercase = Character.isUpperCase(value.codePointAt(0));

        if (invalidSeparator || startsWithUppercase || containsWhitespace(value)) {
            throw new InvalidEmailAddressException();
        }

    }

    private static boolean containsWhitespace(String value) {
        return value.codePoints().anyMatch(
                c -> Character.isWhitespace(c) || Character.isSpaceChar(c)
        );
    }

    private static String normalizeDomain(String value) {
        int at = value.indexOf('@');
        String localPart = value.substring(0, at);
        String domain = value.substring(at + 1);
        return localPart + "@" + domain.toLowerCase(Locale.ROOT);
    }

}
