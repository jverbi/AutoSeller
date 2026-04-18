package com.AutoSeller.Project.user.seller.infrastructure.controllers.controllers;

import java.util.UUID;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AutoSeller.Project.user.customer.app.inputPort.RateSellerInputPort;
import com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest.RateSellerRequest;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;
import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;
import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;
import com.AutoSeller.Project.user.seller.app.SellerDto.RegisterSellerDto;
import com.AutoSeller.Project.user.seller.app.SellerDto.TaxDto;
import com.AutoSeller.Project.user.seller.app.inputPort.DeleteSellerInputport;
import com.AutoSeller.Project.user.seller.app.inputPort.GetSellerInputPort;
import com.AutoSeller.Project.user.seller.app.inputPort.RegisterSellerInputPort;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerAddressInputPort;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerEmailInputPort;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerIdentificationInputPort;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerPasswordInputPort;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerPhoneNumberInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.DataSellerResponse;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.DeleteSellerRequest;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.RegisterSellerRequest;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.UpdateAddressRequest;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.UpdateEmailRequest;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.UpdateIdentificationRequest;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.UpdatePasswordRequest;
import com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest.UpdatePhoneNumberRequest;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.Address.Province;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;



@RestController
@RequestMapping("/auto_seller/V1/seller")
@RequiredArgsConstructor
public class SellerController {

    private final DeleteSellerInputport deleteSellerr;
    private final GetSellerInputPort getSellerData;
    private final RegisterSellerInputPort registerSeller;
    private final UpdateSellerAddressInputPort updateAddress;
    private final UpdateSellerEmailInputPort updateEmail;
    private final UpdateSellerIdentificationInputPort updateIdentification;
    private final UpdateSellerPasswordInputPort updatePassword;
    private final UpdateSellerPhoneNumberInputPort updatePhoneNumber;
    private final RateSellerInputPort rateSellerInputPort;
    
    @PostMapping
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterSellerRequest sellerRequest){

        RegisterSellerDto dataSeller = new RegisterSellerDto(
            sellerRequest.typeSeller(),
            sellerRequest.companyName(),
            new TaxDto(
                sellerRequest.typeSeller(),
                sellerRequest.taxId()
                
            ),
            new AddressDto(
                Province.valueOf(sellerRequest.province().toUpperCase()),
                sellerRequest.city(),
                sellerRequest.zipCode(),
                sellerRequest.street(),
                sellerRequest.numberStreet(),
                sellerRequest.flat(),
                sellerRequest.door()
            ),
            sellerRequest.phoneNumber(),
            sellerRequest.email(),
            sellerRequest.name(),
            sellerRequest.lastName(),
            
            new IdentificationDto(
                sellerRequest.identificationType(),
                sellerRequest.identificationNumber()
            ),
            
            sellerRequest.password()
        );

        registerSeller.registerSeller(dataSeller);
        return new ResponseEntity<>(HttpStatus.CREATED);

    }

    @DeleteMapping("/{sellerId}")
    public ResponseEntity<Void> deleteSeller(@PathVariable UUID sellerId, @Valid @RequestBody DeleteSellerRequest deleteRequest){
        deleteSellerr.deleteSeller(sellerId, deleteRequest.password());

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{sellerId}")
    public ResponseEntity<DataSellerResponse> getDataCustomer(@PathVariable UUID sellerId){
        
        Seller sellerData = getSellerData.getSellerData(sellerId);
        DataSellerResponse sellerResponse = new DataSellerResponse(
        sellerData.getSellerId(),
        sellerData.getTypeSeller(),
        sellerData.getCompanyName().name(),
        sellerData.getTax().typeCompany(),
        sellerData.getEmail().email(),
        sellerData.getPhoneNumber().number(),
        sellerData.getAddress().province(), 
        sellerData.getAddress().city(),
        sellerData.getAddress().zipCode(),
        sellerData.getAddress().street(),
        sellerData.getAddress().numberStreet(),
        sellerData.getAddress().flat(),
        sellerData.getAddress().door(),
        sellerData.getRating().average()
        );

        return ResponseEntity.ok(sellerResponse);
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
    
    @PatchMapping("/{sellerId}/email")
    public ResponseEntity<Void> updateEmail(@PathVariable("sellerId") UUID sellerId, @Valid @RequestBody UpdateEmailRequest email ){

        updateEmail.updateEmail(
            sellerId,
            new UpdateEmailDto(
                email.email()
            ),
            new Password(email.password()).password()
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{sellerId}/identification")
    public ResponseEntity<Void> updateIdentification(@PathVariable("sellerId") UUID sellerId, @Valid @RequestBody UpdateIdentificationRequest identification){

        updateIdentification.updateIdentification(
            sellerId,
            identification.password(),
            new IdentificationDto(
                identification.identificationType(),
                identification.identificationNumber()
            )
        );

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{sellerId}/password")
    public ResponseEntity<Void> updatePassword(@PathVariable("sellerId") UUID sellerId, @Valid @RequestBody UpdatePasswordRequest password){

        updatePassword.updatePassword(
            sellerId,
            new UpdatePasswordDto(
                password.currentPassword(),
                password.newPassword()
            )
        );

        return ResponseEntity.noContent().build();

    }

    @PatchMapping("/{sellerId}/phone_number")
    public ResponseEntity<Void> updatePhoneNumber(@PathVariable("sellerId") UUID sellerId, @Valid @RequestBody UpdatePhoneNumberRequest phoneNumber){

        updatePhoneNumber.updatePhoneNumber(
            sellerId,
            phoneNumber.password(),
            new UpdatePhoneNumberDto(
                phoneNumber.phoneNumber())
        );

        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{customerId}/rate-seller/{sellerId}")
    public ResponseEntity<Void> rateSeller(
        @PathVariable UUID customerId,
        @PathVariable UUID sellerId,
        @RequestBody RateSellerRequest request
    ) {
        rateSellerInputPort.rateSeller(customerId, sellerId, request.rating());
        return ResponseEntity.noContent().build();
    }
}
