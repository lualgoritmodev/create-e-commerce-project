package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.model;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidAgeToCadastre;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.model.utilenum.CustomerStatus;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.BirthDate;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.Cpf;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.CustomerName;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.EmailAddress;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CustomerTest {

    @Test
    public void whenCreateCustomerSucess() {
        Customer customer = customerCreate(
                LocalDate.of(2008,12,28),
                LocalDate.of(2026,12,28));

        assertNotNull(customer);
        assertEquals(CustomerStatus.PENDING_VERIFICATION, customer.getStatus());
    }

    @Test
    public void whenAgenForInvalidException() {

        assertThrows(InvalidAgeToCadastre.class,
                () -> customerCreate(
                        LocalDate.of(2008,12,28),
                        LocalDate.of(2026,12,27)));
    }

    private Customer customerCreate(LocalDate birthDate, LocalDate registrationDate){
        CustomerName name = new CustomerName("Luciano Garcia do Nascimento");
        Cpf cpf = new Cpf("12345678909");
        EmailAddress email = new EmailAddress("teste@hotmail.com");

        return Customer.create(
                name,
                cpf,
                email,
                new BirthDate(birthDate),
                registrationDate);
    }

}
