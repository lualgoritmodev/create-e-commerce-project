package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidNameOfCustomer;

public record CustomerName(String value) {

    public CustomerName {

        validateRequired(value);
        validateFormat(value);

    }

    private static void validateRequired(String value) {
        if(value == null || value.isBlank()) {
            throw new InvalidNameOfCustomer();
        }
    }

    private static void validateFormat(String value) {

        String[] parts = value.strip().split("\\p{javaWhitespace}+");

        for (int index = 0; index < parts.length; index++) {
            String part = parts[index];

            boolean isIntermediate = index > 0 && index < parts.length - 1;

            if (part.equalsIgnoreCase("do")) {
                if(!isIntermediate || !part.equals("do")) {
                    throw new InvalidNameOfCustomer();
                }
                continue;
            }

            if (!Character.isUpperCase(part.codePointAt(0))) {
                throw new InvalidNameOfCustomer();
            }


        }

    }
}
