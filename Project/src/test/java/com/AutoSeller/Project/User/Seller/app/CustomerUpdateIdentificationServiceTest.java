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
import com.AutoSeller.Project.user.seller.app.service.UpdateIdentificationService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;


@ExtendWith(MockitoExtension.class)
public class CustomerUpdateIdentificationServiceTest {

    @InjectMocks
    private UpdateIdentificationService updateIdentificationService;

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @Test
    @DisplayName("Should update seller identification successfully when ID exists")
    void updateIdentificationSuccessfully() {

        UUID sellerId = UUID.randomUUID();
        Seller existingSeller = DataExistingSellerTest.createSeller(sellerId);

        IdentificationDto identification =
            new IdentificationDto(IdentificationTypeEnum.NIE, "X2345678Z");

        when(sellerRepositoryPort.findById(sellerId))
            .thenReturn(Optional.of(existingSeller));

        when(passwordHasher.matches(anyString(), anyString()))
            .thenReturn(true);

        updateIdentificationService.updateIdentification(
            sellerId,
            existingSeller.getPassword().password(),
            identification
        );

        ArgumentCaptor<Seller> sellerCaptor = ArgumentCaptor.forClass(Seller.class);
        verify(sellerRepositoryPort).saveSeller(sellerCaptor.capture());

        Seller savedSeller = sellerCaptor.getValue();

        assertEquals(IdentificationTypeEnum.NIE, savedSeller.getAdminIdentification().type());
        assertEquals("X2345678Z", savedSeller.getAdminIdentification().number());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller ID does not exist")
    void updateIdentificationSellerNotFound() {

        UUID sellerId = UUID.randomUUID();
        IdentificationDto identification =
            new IdentificationDto(IdentificationTypeEnum.NIE, "X2345678Z");

        when(sellerRepositoryPort.findById(sellerId))
            .thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            updateIdentificationService.updateIdentification(
                sellerId,
                "anyPassword",
                identification
            );
        });
    }
}

