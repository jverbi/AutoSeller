package com.AutoSeller.Project.user.customer.domain;

import java.util.UUID;

import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Status;
import com.AutoSeller.Project.user.valueObject.Address.Address;



public class Customer {
    
    private UUID customerId;
    private Identification identification;
    private Name name;
    private LastName lastName;
    private Email email;
    private PhoneNumber phoneNumber;
    private Address address;
    private Password password;
    private Status status;

    public Customer(UUID customerId, Identification identification, Name name, LastName lastName, Email email,
            PhoneNumber phoneNumber, Address address, Password password, Status status) {
        this.customerId = customerId;
        this.identification = identification;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.password = password;
        this.status = Status.ACTIVE;
    }

    //getter
    public UUID getCustomerId() {
        return customerId;
    }
    public Identification getIdentification() {
        return identification;
    }

    public Name getName() {
        return name;
    }
    public LastName getLastName() {
        return lastName;
    }
    public Email getEmail() {
        return email;
    }
    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }
    public Address getAddress() {
        return address;
    }
    public Password getPassword() {
        return password;
    }
    public Status getStatus() {
        return status;
    }

    //metodos para actualizar los datos del cliente
    public void updateName(Name name) {
        this.name = name;
    }
    public void updateLastName(LastName lastName) {
        this.lastName = lastName;
    }
    public void updateEmail(Email email) {
        this.email = email;
    }
    public void updatePhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public void updateAddress(Address address) {
        this.address = address;
    }
    public void updatePassword(Password password) {
        this.password = password;
    }

    public void updateIdentification(Identification identification) {
        this.identification = identification;
    }
    
    public void updateStatus(Status status) {
        this.status = status;
    }

}
