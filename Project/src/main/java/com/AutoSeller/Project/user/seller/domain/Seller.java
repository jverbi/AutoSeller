package com.AutoSeller.Project.user.seller.domain;

import java.util.UUID;

import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.Rating;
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

public class Seller {
    
    private UUID sellerId;
    private TypeSeller typeSeller;
    private CompanyName companyName;
    private TaxId tax;
    private Address address;
    private PhoneNumber phoneNumber;
    private Email email;
    private Name adminName;
    private LastName adminLastName;
    private Identification adminIdentification;
    private Password password;
    private Status status;
    private Rating rating;


    // Constructor de creación: inicializa status ACTIVE y rating por defecto
    public Seller(UUID sellerId, TypeSeller typeSeller, CompanyName companyName, TaxId tax, Address address,
            PhoneNumber phoneNumber, Email email, Name adminName, LastName adminLastName,
            Identification adminIdentification, Password password, Status status) {
        this.sellerId = sellerId;
        this.typeSeller = typeSeller;
        this.companyName = companyName;
        this.tax = tax;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.adminName = adminName;
        this.adminLastName = adminLastName;
        this.adminIdentification = adminIdentification;
        this.password = password;
        this.status = Status.ACTIVE;
        this.rating = Rating.defaultRating();
    }

    // Constructor de reconstitución: restaura el estado completo desde persistencia
    public Seller(UUID sellerId, TypeSeller typeSeller, CompanyName companyName, TaxId tax, Address address,
            PhoneNumber phoneNumber, Email email, Name adminName, LastName adminLastName,
            Identification adminIdentification, Password password, Status status, Rating rating) {
        this.sellerId = sellerId;
        this.typeSeller = typeSeller;
        this.companyName = companyName;
        this.tax = tax;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.adminName = adminName;
        this.adminLastName = adminLastName;
        this.adminIdentification = adminIdentification;
        this.password = password;
        this.status = status;
        this.rating = rating;
    }

    //getter
    public UUID getSellerId() {
        return sellerId;
    }
    
    public TypeSeller getTypeSeller() {
        return typeSeller;
    }
    public CompanyName getCompanyName() {
        return companyName;
    }
    public TaxId getTax() {
        return tax;
    }
    public Address getAddress() {
        return address;
    }
    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }
    public Email getEmail() {
        return email;
    }
    public Name getAdminName() {
        return adminName;
    }
    public LastName getAdminLastName() {
        return adminLastName;
    }
    public Identification getAdminIdentification() {
        return adminIdentification;
    }
    public Password getPassword() {
        return password;
    }
    public Status getStatus() {
        return status;
    }
    public Rating getRating() {
        return rating;
    }
    

    //Update methods

    public void updateCompanyName(CompanyName companyName) {
        this.companyName = companyName;
    }
    public void updateTypeSeller(TypeSeller typeSeller) {
        this.typeSeller = typeSeller;
    }

    public void updateTax(TaxId tax) {
        this.tax = tax;
    }

    public void updateAddress(Address address) {
        this.address = address;
    }

    public void updatePhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void updateEmail(Email email) {
        this.email = email;
    }

    public void updateAdminName(Name adminName) {
        this.adminName = adminName;
    }

    public void updateAdminLastName(LastName adminLastName) {
        this.adminLastName = adminLastName;
    }

    public void updateAdminIdentification(Identification adminIdentification) {
        this.adminIdentification = adminIdentification;
    }

    public void updatePassword(Password password) {
        this.password = password;
    }

    public void updateStatus(Status status) {
        this.status = status;
    }


    public void addRating(int newRating) {
        this.rating = this.rating.addRating(newRating);
    }

}