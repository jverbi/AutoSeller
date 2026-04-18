package com.AutoSeller.Project.User.Customer.app;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.user.customer.app.Service.RateSellerService;
import com.AutoSeller.Project.user.customer.app.inputPort.SellerRatingPort;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;

class RateSellerServiceTest {

    private SellerRatingPort sellerRatingPort;
    private CustomerRepositoryPort customerRepositoryPort;
    private RateSellerService rateSellerService;

    @BeforeEach
    void setUp() {
        sellerRatingPort = mock(SellerRatingPort.class);
        customerRepositoryPort = mock(CustomerRepositoryPort.class);
        rateSellerService = new RateSellerService(sellerRatingPort, customerRepositoryPort);
    }

    @Test
    @DisplayName("Should rate seller when rating is valid")
    void shouldRateSellerWhenRatingIsValid() {
        UUID customerId = UUID.randomUUID();
        UUID sellerId = UUID.randomUUID();

        // Simular que el customer existe
        when(customerRepositoryPort.findById(customerId)).thenReturn(null);

        rateSellerService.rateSeller(customerId, sellerId, 5);

        verify(customerRepositoryPort, times(1)).findById(customerId);
        verify(sellerRatingPort, times(1)).addRatingToSeller(sellerId, 5);
    }

    @Test
    @DisplayName("Should throw exception when rating is below 1 or above 5")
    void shouldThrowExceptionForInvalidRating() {
        UUID customerId = UUID.randomUUID();
        UUID sellerId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class,
            () -> rateSellerService.rateSeller(customerId, sellerId, 0));

        assertThrows(IllegalArgumentException.class,
            () -> rateSellerService.rateSeller(customerId, sellerId, 6));

        // Verificar que NO se llama a los puertos
        verify(customerRepositoryPort, never()).findById(any());
        verify(sellerRatingPort, never()).addRatingToSeller(any(), anyInt());
    }

    @Test
    @DisplayName("Should check customer exists before rating seller")
    void shouldCheckCustomerExistsBeforeRatingSeller() {
        UUID customerId = UUID.randomUUID();
        UUID sellerId = UUID.randomUUID();

        when(customerRepositoryPort.findById(customerId)).thenReturn(null);

        rateSellerService.rateSeller(customerId, sellerId, 4);

        verify(customerRepositoryPort, times(1)).findById(customerId);
        verify(sellerRatingPort, times(1)).addRatingToSeller(sellerId, 4);
    }
}
