package com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.model;

import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.BlockedCustomerException;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidAgeToCadastre;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidBirthDateDomainException;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidEmailAddressException;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.exception.InvalidStatusException;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.model.utilenum.CustomerStatus;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.BirthDate;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.Cpf;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.CustomerName;
import com.luciano.projeto.ecommerce.projeto_estudo_ecommerce.domain.valueobject.EmailAddress;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;
public class Customer {

    private UUID id;
    private CustomerName name;
    private Cpf cpf;
    private EmailAddress emailAddress;
    private BirthDate birthDate;
    private CustomerStatus status;

    private static final int MINIMUM_REGISTRATION_AGE = 18;
    private static final String CONFIRM_VERIFICATION = "confirm verification";
    private static final String REACTIVATE_CUSTOMER = "reactivate customer";
    private static final String DEACTIVATE_CUSTOMER = "deactivate customer";

    private Customer() {
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public EmailAddress getEmail() {
        return emailAddress;
    }

    public void confirmVerification() {
        requireStatus(CustomerStatus.PENDING_VERIFICATION, CONFIRM_VERIFICATION);
        this.status = CustomerStatus.ACTIVE;
    }

    public void reactivate() {
        requireStatus(CustomerStatus.INACTIVE, REACTIVATE_CUSTOMER);
        this.status = CustomerStatus.ACTIVE;
    }

    public void deactivate() {
        requireStatus(CustomerStatus.ACTIVE, DEACTIVATE_CUSTOMER);
        this.status = CustomerStatus.INACTIVE;
    }

    public void block() {
        if(this.status == CustomerStatus.BLOCKED) {

            throw new BlockedCustomerException();
        }

        this.status = CustomerStatus.BLOCKED;
    }

    public void changeEmail(EmailAddress emailAddress) {

        if(emailAddress == null) {
            throw new InvalidEmailAddressException();
        }

        this.emailAddress = emailAddress;
    }

    public void changeBirthDate(BirthDate birthDate) {

        if(birthDate == null) {
            throw new InvalidBirthDateDomainException();
        }

        this.birthDate = birthDate;
    }

    private void requireStatus(CustomerStatus expectedStatus, String action) {
        if(this.status != expectedStatus) {
            throw new InvalidStatusException(
                    "Cannot"+ action + " while customer status is " + this.status
            );
        }

    }

    public static Customer create(
            CustomerName customerName,
            Cpf cpf,
            EmailAddress emailAddress,
            BirthDate birthDate,
            LocalDate registrationDate
    ) {
        Objects.requireNonNull(customerName, "Customer is required");
        Objects.requireNonNull(cpf, "CPF is required");
        Objects.requireNonNull(emailAddress, "E-mail is required");
        Objects.requireNonNull(birthDate, "BirthDate is required");
        Objects.requireNonNull(registrationDate, "RegistrationDate is required");

        int ageInYears = birthDate.ageOn(registrationDate).getYears();

        if(ageInYears < MINIMUM_REGISTRATION_AGE){
            throw new InvalidAgeToCadastre();
        }

        Customer customer = new Customer();

        customer.id = UUID.randomUUID();
        customer.name = customerName;
        customer.cpf = cpf;
        customer.changeEmail(emailAddress);
        customer.changeBirthDate(birthDate);
        customer.status = CustomerStatus.PENDING_VERIFICATION;

        return customer;

    }

}
