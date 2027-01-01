package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception;

public class InvalidBirthDateDomainException extends RuntimeException {

        public InvalidBirthDateDomainException() {
            super("A data de nascimento não pode ser NULL");
        }
}
