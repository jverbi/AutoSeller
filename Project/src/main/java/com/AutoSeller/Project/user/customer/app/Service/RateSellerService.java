package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.customer.app.inputPort.RateSellerInputPort;
import com.AutoSeller.Project.user.customer.app.inputPort.SellerRatingPort;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;

@Service
public class RateSellerService implements RateSellerInputPort {

    private final SellerRatingPort sellerRatingPort;
    private final CustomerRepositoryPort customerRepositoryPort;

    public RateSellerService(SellerRatingPort sellerRatingPort, CustomerRepositoryPort customerRepositoryPort) {
        this.sellerRatingPort = sellerRatingPort;
        this.customerRepositoryPort = customerRepositoryPort;
    }

    @Override
    @Transactional
    public void rateSeller(UUID customerId, UUID sellerId, int rating) {

        if (rating < 1 || rating > 5) {
            throw new ValidationObjectException("Rating must be between 1 and 5");
        }

        // Verificar que el customer existe antes de permitirle valorar
        customerRepositoryPort.findById(customerId)
            .orElseThrow(() -> new DataNotFoundException("Customer not found with id: " + customerId));

        sellerRatingPort.addRatingToSeller(sellerId, rating);
    }
}
