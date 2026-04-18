package com.AutoSeller.Project.user.customer.infrastructure.Controller.controllers;

import java.util.UUID;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AutoSeller.Project.user.customer.app.dtoCustomer.RegisterCustomerDto;
import com.AutoSeller.Project.user.customer.app.inputPort.DeleteCustomerInputport;
import com.AutoSeller.Project.user.customer.app.inputPort.GetCustomerInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.RegisterCustomerInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdateAddressInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdateEmailInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdateIdentificationInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdatePasswordInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdatePhoneNumberInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.DataCustomerResponse;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.DeleteCustomerRequest;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.RegisterCustomerRequest;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.UpdateAddressRequest;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.UpdateEmailRequest;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.UpdateIdentificationRequest;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.UpdatePasswordRequest;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.UpdatePhoneNumberRequest;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;
import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;
import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.Address.Province;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;



@RestController
@RequestMapping("/auto_seller/V1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final DeleteCustomerInputport deleteCustomer;
    private final GetCustomerInputPort getCustomerData;
    private final RegisterCustomerInputPort registerCustomer;
    private final UpdateAddressInputPort updateAddress;
    private final UpdateEmailInputPort updateEmail;
    private final UpdateIdentificationInputPort updateIdentification;
    private final UpdatePasswordInputPort updatePassword;
    private final UpdatePhoneNumberInputPort updatePhoneNumber;
    
    @PostMapping
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterCustomerRequest customerRequest){

        RegisterCustomerDto dataCustomer = new RegisterCustomerDto(
            new IdentificationDto(
                customerRequest.identificationType(),
                customerRequest.identificationNumber()
            ),
            customerRequest.name(),
            customerRequest.lastName(),
            customerRequest.email(),
            customerRequest.phoneNumber(),
            new AddressDto(
                Province.valueOf(customerRequest.province().toUpperCase()),
                customerRequest.city(),
                customerRequest.zipCode(),
                customerRequest.street(),
                customerRequest.numberStreet(),
                customerRequest.flat(),
                customerRequest.door()
            ),
            customerRequest.password()
        );

        registerCustomer.registerCustomer(dataCustomer);
        return new ResponseEntity<>(HttpStatus.CREATED);

    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable UUID customerId, @Valid @RequestBody DeleteCustomerRequest deleteRequest){
        deleteCustomer.deleteCustomer(customerId, deleteRequest.password());

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<DataCustomerResponse> getDataCustomer(@PathVariable UUID customerId){
        
        Customer customerData = getCustomerData.getCustomerData(customerId);
        DataCustomerResponse customerResponse = new DataCustomerResponse(
        customerData.getCustomerId(),
        customerData.getName().name(),
        customerData.getLastName().lastName(),
        customerData.getEmail().email(),
        customerData.getPhoneNumber().number(),
        customerData.getAddress().province(), 
        customerData.getAddress().city(),
        customerData.getAddress().zipCode(),
        customerData.getAddress().street(),
        customerData.getAddress().numberStreet(),
        customerData.getAddress().flat(),
        customerData.getAddress().door()
        );

        return ResponseEntity.ok(customerResponse);
    }

    @PatchMapping("/{customerId}/address")
    public ResponseEntity<Void> updateAddress(@PathVariable("customerId") UUID customerId, @Valid @RequestBody UpdateAddressRequest address){

        updateAddress.updateAddress(
            customerId,
            new AddressDto(
                Province.valueOf(address.province().toUpperCase()),
                address.city(),
                address.zipCode(),
                address.street(),
                address.numberStreet(),
                address.flat(),
                address.door()
            )

        );



        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{customerId}/email")
    public ResponseEntity<Void> updateEmail(@PathVariable("customerId") UUID customerId, @Valid @RequestBody UpdateEmailRequest email ){

        updateEmail.updateEmail(
            customerId,
            new UpdateEmailDto(
                email.email()
            ),
            new Password(email.password())
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{customerId}/identification")
    public ResponseEntity<Void> updateIdentification(@PathVariable("customerId") UUID customerId, @Valid @RequestBody UpdateIdentificationRequest identification){

        updateIdentification.updateIdentification(
            customerId,
            identification.password(),
            new IdentificationDto(
                identification.identificationType(),
                identification.identificationNumber()
            )
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{customerId}/password")
    public ResponseEntity<Void> updatePassword(@PathVariable("customerId") UUID customerId, @Valid @RequestBody UpdatePasswordRequest password){

        updatePassword.updatePassword(
            customerId,
            new UpdatePasswordDto(
                password.currentPassword(),
                password.newPassword()
            )
        );

        return ResponseEntity.noContent().build();

    }

    @PatchMapping("/{customerId}/phone_number")
    public ResponseEntity<Void> updatePhoneNumber(@PathVariable("customerId") UUID customerId, @Valid @RequestBody UpdatePhoneNumberRequest phoneNumber){

        updatePhoneNumber.updatePhoneNumber(
            customerId,
            phoneNumber.password(),
            new UpdatePhoneNumberDto(
                phoneNumber.phoneNumber())
        );

        return ResponseEntity.noContent().build();
    }
    
}
