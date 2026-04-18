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
import com.AutoSeller.Project.user.seller.app.service.UpdatePasswordService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;

@ExtendWith(MockitoExtension.class)
public class CustomerUpdatePasswordServiceTest {

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private UpdatePasswordService updatePasswordService;

    @Test
    @DisplayName("Should update seller password successfully when ID exists")
    void updatePasswordSuccessfully() {

        UUID sellerId = UUID.randomUUID();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        UpdatePasswordDto newPassword = new UpdatePasswordDto(
            "Autoseller123!",
            "NewPassword123!"
        );

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.of(existingSeller));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);
        when(passwordHasher.encode("NewPassword123!")).thenReturn("hashedValue123");

        updatePasswordService.updatePassword(sellerId, newPassword);

        ArgumentCaptor<Seller> sellerCaptor = ArgumentCaptor.forClass(Seller.class);
        verify(sellerRepositoryPort).saveSeller(sellerCaptor.capture());

        Seller savedSeller = sellerCaptor.getValue();

        assertEquals("hashedValue123", savedSeller.getPassword().password());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller ID does not exist")
    void updatePasswordSellerNotFound() {

        UUID sellerId = UUID.randomUUID();
        UpdatePasswordDto newPassword = new UpdatePasswordDto(
            "Autoseller123!",
            "NewPassword123!"
        );

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            updatePasswordService.updatePassword(sellerId, newPassword);
        });
    }
}

