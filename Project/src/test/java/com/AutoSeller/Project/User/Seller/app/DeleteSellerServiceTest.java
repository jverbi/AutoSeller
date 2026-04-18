package com.AutoSeller.Project.User.Seller.app;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.seller.app.service.DeleteSellerService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Status;

@ExtendWith(MockitoExtension.class)
public class DeleteSellerServiceTest {

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private DeleteSellerService deleteSellerService;

    @Test
    @DisplayName("Should logically delete seller when password is correct")
    void deleteSellerLogicallySuccessfully() {

        UUID sellerId = UUID.randomUUID();
        String rawPassword = "SafePass123!";

        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.of(existingSeller));
        when(passwordHasher.matches(eq(rawPassword), anyString())).thenReturn(true);

        deleteSellerService.deleteSeller(sellerId, rawPassword);

        verify(sellerRepositoryPort).saveSeller(
            org.mockito.ArgumentMatchers.argThat(seller ->
                seller.getStatus() == Status.INACTIVE &&
                seller.getSellerId().equals(sellerId)
            )
        );
    }

    @Test
    @DisplayName("Should throw BadCredentialsException when password is incorrect")
    void shouldThrowExceptionWhenPasswordIsIncorrect() {

        UUID sellerId = UUID.randomUUID();
        String wrongPassword = "wrongPassword";

        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.of(existingSeller));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(false);

        assertThrows(BadCredentialsException.class, () -> {
            deleteSellerService.deleteSeller(sellerId, wrongPassword);
        });

        verify(sellerRepositoryPort, never()).saveSeller(any());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller does not exist")
    void shouldThrowExceptionWhenSellerNotFound() {

        UUID nonExistentId = UUID.randomUUID();

        when(sellerRepositoryPort.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            deleteSellerService.deleteSeller(nonExistentId, "anyPassword");
        });
    }
}

