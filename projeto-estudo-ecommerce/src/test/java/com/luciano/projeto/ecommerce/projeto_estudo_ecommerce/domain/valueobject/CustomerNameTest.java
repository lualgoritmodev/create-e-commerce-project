package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidNameOfCustomer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CustomerNameTest {

    @Test
    public void shouldPreserveNameWithLowercaseParticle() {

        String name = "Luciano Garcia do Nascimento";
        CustomerName responseName = new CustomerName(name);

        assertEquals(name, responseName.value());

    }

    @Test
    public void shouldRejectLowercaseFirstName() {

        assertThrows(InvalidNameOfCustomer.class,
                () -> new CustomerName("luciano Garcia do Nascimento"));

    }

    @Test
    public void shouldRejectLowercaseLastName() {

        assertThrows(InvalidNameOfCustomer.class,
                () -> new CustomerName("Luciano Garcia do nascimento"));

    }

    @Test
    public void shouldRejectUpercaseBeetweenName() {

        assertThrows(InvalidNameOfCustomer.class,
                () -> new CustomerName("Luciano Garcia Do Nascimento"));

    }

}
