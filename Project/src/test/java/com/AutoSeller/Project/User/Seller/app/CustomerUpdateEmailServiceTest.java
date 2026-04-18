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
import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;
import com.AutoSeller.Project.user.seller.app.service.UpdateEmailService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Password;

@ExtendWith(MockitoExtension.class)
public class CustomerUpdateEmailServiceTest {

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private UpdateEmailService updateEmailService;

    @Test
    @DisplayName("Should update seller email successfully when ID exists")
    void updateEmailSuccessfully(){

        UUID sellerId = UUID.randomUUID();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);
        UpdateEmailDto newEmail = new UpdateEmailDto("new.email@example.com");

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.of(existingSeller));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);

        updateEmailService.updateEmail(
            sellerId,
            newEmail,
            existingSeller.getPassword().password()
        );

        ArgumentCaptor<Seller> sellerCaptor = ArgumentCaptor.forClass(Seller.class);
        verify(sellerRepositoryPort).saveSeller(sellerCaptor.capture());

        Seller savedSeller = sellerCaptor.getValue();

        assertEquals("new.email@example.com", savedSeller.getEmail().email());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller ID does not exist")
    void updateEmailShouldFailWhenSellerNotFound() {

        UUID sellerId = UUID.randomUUID();
        UpdateEmailDto newEmail = new UpdateEmailDto("new.email@example.com");

        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            updateEmailService.updateEmail(
                sellerId,
                newEmail,
                new Password("anyPassword").password()
            );
        });
    }

    @Test
    @DisplayName("Should throw ValidationObjectException when new email is invalid")
    void updateEmailShouldFailWhenEmailIsInvalid() {

        UUID sellerId = UUID.randomUUID();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        // Email inválido
        UpdateEmailDto newEmail = new UpdateEmailDto("invalid-email");


        assertThrows(ValidationObjectException.class, () -> {
            updateEmailService.updateEmail(
                sellerId,
                newEmail,
                existingSeller.getPassword().password()
            );
        });
    }
}

