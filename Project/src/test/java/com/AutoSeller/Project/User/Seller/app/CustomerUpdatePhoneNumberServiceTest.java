package com.AutoSeller.Project.User.Seller.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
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
import com.AutoSeller.Project.user.seller.app.service.UpdatePhoneNumberService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;



@ExtendWith(MockitoExtension.class)
public class CustomerUpdatePhoneNumberServiceTest {

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private UpdatePhoneNumberService updatePhoneNumberService;

    @Test
    @DisplayName("Should update seller phone number successfully when ID exists")
    void updatePhoneNumberSuccessfully() {

        UUID sellerId = UUID.randomUUID();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        UpdatePhoneNumberDto newPhoneNumber = new UpdatePhoneNumberDto("600000001");

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.of(existingSeller));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);

        updatePhoneNumberService.updatePhoneNumber(
            sellerId,
            existingSeller.getPassword().password(),
            newPhoneNumber
        );

        ArgumentCaptor<Seller> sellerCaptor = ArgumentCaptor.forClass(Seller.class);
        verify(sellerRepositoryPort).saveSeller(sellerCaptor.capture());

        Seller savedSeller = sellerCaptor.getValue();

        assertEquals(newPhoneNumber.phoneNumber(), savedSeller.getPhoneNumber().number());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller ID does not exist")
    void updatePhoneNumberSellerNotFound() {

        UUID sellerId = UUID.randomUUID();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);
        UpdatePhoneNumberDto newPhoneNumber = new UpdatePhoneNumberDto("600000001");

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            updatePhoneNumberService.updatePhoneNumber(
                sellerId,
                existingSeller.getPassword().password(),
                newPhoneNumber
            );
        });
    }
}
