package com.AutoSeller.Project.user.seller.infrastructure.adapter.Mappers;

import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.Rating;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TaxId;
import com.AutoSeller.Project.user.seller.infrastructure.Entity.SellerEntity;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Address.Address;

public class SellerMapper {

    public static SellerEntity toEntity(Seller seller) {

        SellerEntity sellerEntity = new SellerEntity();
        sellerEntity.setSellerId(seller.getSellerId());
        sellerEntity.setTypeSeller(seller.getTypeSeller());
        sellerEntity.setCompanyName(seller.getCompanyName().name());
        sellerEntity.setTaxId(seller.getTax().taxId());
        sellerEntity.setTypeCompany(seller.getTax().typeCompany());
        sellerEntity.setTypeIdentification(seller.getAdminIdentification().type());
        sellerEntity.setNumberIdentification(seller.getAdminIdentification().number());
        sellerEntity.setName(seller.getAdminName().name());
        sellerEntity.setLastName(seller.getAdminLastName().lastName());
        sellerEntity.setEmail(seller.getEmail().email());
        sellerEntity.setPhoneNumber(seller.getPhoneNumber().number());
        sellerEntity.setProvince(seller.getAddress().province());
        sellerEntity.setCity(seller.getAddress().city());
        sellerEntity.setZipCode(seller.getAddress().zipCode());
        sellerEntity.setStreet(seller.getAddress().street());
        sellerEntity.setNumberStreet(seller.getAddress().numberStreet());
        sellerEntity.setFlat(seller.getAddress().flat());
        sellerEntity.setDoor(seller.getAddress().door());
        sellerEntity.setPassword(seller.getPassword().password());
        sellerEntity.setStatus(seller.getStatus());
        // Guardamos totalPoints (suma acumulada), NO el promedio
        sellerEntity.setTotalPoints(seller.getRating().totalPoints());
        sellerEntity.setNumberOfRatings(seller.getRating().numberOfRatings());

        return sellerEntity;
    }

    public static Seller toDomain(SellerEntity sellerEntity) {

        // Restauramos el Rating completo desde BD para que addRating() siga acumulando correctamente
        Rating rating = new Rating(sellerEntity.getTotalPoints(), sellerEntity.getNumberOfRatings());

        return new Seller(
            sellerEntity.getSellerId(),
            sellerEntity.getTypeSeller(),
            new CompanyName(
                sellerEntity.getTypeSeller(),
                sellerEntity.getCompanyName()),
            new TaxId(
                sellerEntity.getTypeSeller(),
                sellerEntity.getTaxId(),
                sellerEntity.getTypeCompany()),
            new Address(
                sellerEntity.getProvince(),
                sellerEntity.getCity(),
                sellerEntity.getZipCode(),
                sellerEntity.getStreet(),
                sellerEntity.getNumberStreet(),
                sellerEntity.getFlat(),
                sellerEntity.getDoor()),
            new PhoneNumber(sellerEntity.getPhoneNumber()),
            new Email(sellerEntity.getEmail()),
            new Name(sellerEntity.getName()),
            new LastName(sellerEntity.getLastName()),
            new Identification(
                sellerEntity.getTypeIdentification(),
                sellerEntity.getNumberIdentification()),
            new Password(sellerEntity.getPassword()),
            sellerEntity.getStatus(),
            rating  // constructor de reconstitución: restaura el rating real desde BD
        );
    }
}