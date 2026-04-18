package com.AutoSeller.Project.User.Seller.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.seller.app.service.UpdateAddressService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Address.Province;

@ExtendWith(MockitoExtension.class)
public class CustomerUpdateAddressServiceTest {

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private UpdateAddressService updateAddressService;

    @Test
    @DisplayName("Should update seller address successfully when ID exists")
    void updateAddressSuccessfully() {

        UUID sellerId = UUID.randomUUID();
        AddressDto addressDto = DataExistingSellerTest.createValidAddress();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        when(sellerRepositoryPort.findById(sellerId))
            .thenReturn(Optional.of(existingSeller));

        updateAddressService.updateAddress(sellerId, addressDto);

        ArgumentCaptor<Seller> sellerCaptor = ArgumentCaptor.forClass(Seller.class);
        verify(sellerRepositoryPort).saveSeller(sellerCaptor.capture());

        Seller savedSeller = sellerCaptor.getValue();

        assertEquals(Province.MADRID, savedSeller.getAddress().province());
        assertEquals("Madrid", savedSeller.getAddress().city());
        assertEquals("28001", savedSeller.getAddress().zipCode());
        assertEquals("Calle Mayor", savedSeller.getAddress().street());
        assertEquals("10", savedSeller.getAddress().numberStreet());
        assertEquals(2, savedSeller.getAddress().flat());
        assertEquals("2", savedSeller.getAddress().door());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller is not found")
    void updateAddressShouldFailWhenSellerNotFound() {

        UUID sellerId = UUID.randomUUID();
        AddressDto addressDto = DataExistingSellerTest.createValidAddress();

        when(sellerRepositoryPort.findById(sellerId))
            .thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            updateAddressService.updateAddress(sellerId, addressDto);
        });
    }
}


