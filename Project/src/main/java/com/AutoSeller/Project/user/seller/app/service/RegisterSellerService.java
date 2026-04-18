package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.seller.app.SellerDto.RegisterSellerDto;
import com.AutoSeller.Project.user.seller.app.inputPort.RegisterSellerInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TaxId;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Status;
import com.AutoSeller.Project.user.valueObject.Address.Address;

import jakarta.transaction.Transactional;

@Service
public class RegisterSellerService implements RegisterSellerInputPort {

    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public RegisterSellerService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordHasher) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void registerSeller(RegisterSellerDto registerSeller) {

        Email email = new Email(registerSeller.email());

        if (sellerRepositoryPort.existsByEmail(email.email())) {
            throw new DataExistException("Email " + email + " is already registered");
        }

        UUID id = UUID.randomUUID();
        TypeSeller typeSeller = registerSeller.typeSeller();
        Name name = new Name(registerSeller.adminName());
        LastName lastName = new LastName(registerSeller.adminLastName());
        PhoneNumber phone = new PhoneNumber(registerSeller.phoneNumber());

        CompanyName companyName = new CompanyName(
            typeSeller,
            registerSeller.companyName()
        );

        TaxId taxId = new TaxId(
            typeSeller,
            registerSeller.tax().taxId(),
            null
        );

        Address address = new Address(
            registerSeller.address().province(),
            registerSeller.address().city(),
            registerSeller.address().zipCode(),
            registerSeller.address().street(),
            registerSeller.address().numberStreet(),
            registerSeller.address().flat(),
            registerSeller.address().door()
        );

        Password password = Password.createValidating(registerSeller.password());
        String hashedPassword = passwordHasher.encode(password.password());
        Password hashedPasswordValid = Password.fromHash(hashedPassword);

        Identification identification = new Identification(
            registerSeller.adminIdentification().type(),
            registerSeller.adminIdentification().number()
        );

        Status status = Status.ACTIVE;

        // ⭐ El rating NO se pasa. El dominio lo inicializa con Rating.defaultRating()
        Seller seller = new Seller(
            id,
            typeSeller,
            companyName,
            taxId,
            address,
            phone,
            email,
            name,
            lastName,
            identification,
            hashedPasswordValid,
            status
        );

        sellerRepositoryPort.saveSeller(seller);
    }
}

