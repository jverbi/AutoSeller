package com.AutoSeller.Project.User.Customer.app;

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

import com.AutoSeller.Project.user.customer.app.Service.RegisterCustomerService;
import com.AutoSeller.Project.user.customer.app.dtoCustomer.RegisterCustomerDto;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import com.AutoSeller.Project.user.valueObject.Address.Province;

@ExtendWith(MockitoExtension.class)
public class RegisterCustomerTest {
    
    @Mock
    private CustomerRepositoryPort customerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private RegisterCustomerService registerCustomerService;

    @Test
    void RegisterCustomerSuccessfully(){
        RegisterCustomerDto registerCustomerDto = createValidRegisterDto();

        when(customerRepositoryPort.existsByEmail(anyString())).thenReturn(false);
        when(passwordHasher.encode(anyString())).thenReturn("encoded-password");

        registerCustomerService.registerCustomer(registerCustomerDto);

        verify(customerRepositoryPort, times(1)).saveCustomer(any());
        verify(passwordHasher).encode(anyString());

    }
    private RegisterCustomerDto createValidRegisterDto() {
        return new RegisterCustomerDto(
            new IdentificationDto(IdentificationTypeEnum.DNI, "12345678Z"),
            "Juan",
            "Perez",
            "juan@example.com",
            "600000000",
            new AddressDto(
                Province.MADRID, "Madrid", "28001", 
                "Calle Mayor", "10", 2, "2"
            ),
            "AutoSeller123!"
        );
        
    }
}
