package com.AutoSeller.Project.User.Seller.app;

import java.util.UUID;


import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TaxId;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Status;
import com.AutoSeller.Project.user.valueObject.Address.Address;
import com.AutoSeller.Project.user.valueObject.Address.Province;


public class DataExistingSellerTest {
    
    public static AddressDto createValidAddress() {
        return new AddressDto(
           Province.MADRID, 
            "Madrid", 
            "28001", 
            "Calle Mayor", 
            "10", 
            2, 
            "2"
        );
    }

    public static Seller createSeller(UUID id) {
        TypeSeller type = TypeSeller.INDIVIDUAL;
        return new Seller(
            id,
            type,
            new CompanyName(type, null),
            new TaxId(type, null, null),
            new Address(Province.BARCELONA, "BCN", "08001", "Calle Falsa", "1", 1, "A"),
            new PhoneNumber("600000000"),
            new Email("martin.lopez@example.com"),
            new Name("Martin"),
            new LastName("Lopez"),
            new Identification(IdentificationTypeEnum.DNI, "12345678A"),
            new Password("Autoseller123!"),
            Status.ACTIVE
        );
    }
}
