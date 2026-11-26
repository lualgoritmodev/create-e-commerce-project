package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidCpfException;

import java.util.regex.Pattern;

public record Cpf(String value) {

    private static final Pattern CPF_FORMAT =
            Pattern.compile("[0-9]{11}|[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}");

    public Cpf {
        validateRequired(value);
        String trimmedValue = value.strip();
        validateFormat(trimmedValue);

        value = normalize(trimmedValue);
        validateNotAllDigitsEqual(value);
        validateCheckDigits(value);
    }

    private static void validateRequired(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidCpfException();
        }

    }

    private static void validateFormat(String value) {
        if(!CPF_FORMAT.matcher(value).matches()) {
            throw new InvalidCpfException();
        }

    }

    private static String normalize(String value) {
        return value.replace(".", "")
                .replace("-", "");
    }

    private static int calculateCheckDigit(String digits, int digitCount,
                                           int initialWeight) {
        int sum = 0;
        for(int index = 0; index < digitCount; index++) {
            int digit = Character.digit(digits.charAt(index), 10);
            int weight = initialWeight + index;
            sum += digit * weight;
        }

        int remainder = sum % 11;
        return remainder == 10 ? 0 : remainder;
    }

    private static void validateNotAllDigitsEqual(String digits) {
        char first = digits.charAt(0);

        for (int index = 1; index < digits.length(); index++) {
            if (digits.charAt(index) != first) {
                return;
            }
        }

        throw new InvalidCpfException();
    }

    private static void validateCheckDigits(String digits) {
        int expectedFirst = calculateCheckDigit(digits, 9, 1);
        int informedFirst = Character.digit(digits.charAt(9), 10);

        if (expectedFirst != informedFirst) {
            throw new InvalidCpfException();
        }

        int expectedSecond = calculateCheckDigit(digits, 10, 0);
        int informedSecond = Character.digit(digits.charAt(10), 10);

        if (expectedSecond != informedSecond) {
            throw new InvalidCpfException();
        }
    }

}
