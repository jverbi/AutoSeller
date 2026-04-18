package com.AutoSeller.Project.User.Seller.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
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

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.seller.app.service.GetSellerService;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;

@ExtendWith(MockitoExtension.class)
public class GetCustomerServiceTest {

    @Mock
    private SellerRepositoryPort sellerRepositoryPort;

    @InjectMocks
    private GetSellerService getSellerService;

    @Test
    @DisplayName("Should return seller data successfully when ID exists")
    void getSellerDataSuccessfully() {

        UUID sellerId = UUID.randomUUID();

        Seller mockSeller = mock(Seller.class);
        
        when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.of(mockSeller));

        Seller result = getSellerService.getSellerData(sellerId);

        assertNotNull(result, "El vendedor devuelto no debería ser nulo");

        verify(sellerRepositoryPort, times(1)).findById(sellerId);

        assertEquals(mockSeller, result);

    }

    @Test
    @DisplayName("Should throw DataNotFoundException when seller ID does not exist")
    void shouldThrowExceptionWhenSellerNotFound() {
    
       UUID sellerId = UUID.randomUUID();
       when(sellerRepositoryPort.findById(sellerId)).thenReturn(Optional.empty());

    
        assertThrows(DataNotFoundException.class, () -> {
           getSellerService.getSellerData(sellerId);
        });
    }
    
}
