package com.AutoSeller.Project.User.Seller.app;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.seller.app.SellerDto.RegisterSellerDto;
import com.AutoSeller.Project.user.seller.app.SellerDto.TaxDto;
import com.AutoSeller.Project.user.seller.app.service.RegisterSellerService;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import com.AutoSeller.Project.user.valueObject.Address.Province;

@ExtendWith(MockitoExtension.class)
public class RegisterCustomerTest {
    
    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private RegisterSellerService registerSellerService;

    @Test
    void RegisterSellerSuccessfully(){
        RegisterSellerDto registerSellerDto = createValidRegisterDto();

        when(sellerRepositoryPort.existsByEmail(anyString())).thenReturn(false);
        when(passwordHasher.encode(anyString())).thenReturn("encoded-password");

        registerSellerService.registerSeller(registerSellerDto);

        verify(sellerRepositoryPort, times(1)).saveSeller(any());
        verify(passwordHasher).encode(anyString());

    }
    private RegisterSellerDto createValidRegisterDto() {
        return new RegisterSellerDto(
        TypeSeller.INDIVIDUAL,              
        "AutoSeller S.L.",                    
        new TaxDto(TypeSeller.INDIVIDUAL, null),
        new AddressDto(
            Province.MADRID,
            "Madrid",
            "28001",
            "Calle Mayor",
            "10",
            2,
            "2"
        ),
        "600000000",
        "juan@example.com",
        "Juan",
        "Perez",
        new IdentificationDto(IdentificationTypeEnum.DNI, "12345678Z"),
        "AutoSeller123!"
    );
        
    }
}
