package com.AutoSeller.Project.User.Customer.app;

import java.util.UUID;

import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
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


public class DataExistingCustomerTest {
    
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

    public static Customer createCustomer(UUID id) {
        return new Customer(
            id, 
            new Identification(IdentificationTypeEnum.DNI, "12345678A"), 
            new Name( "Martin"),
            new LastName("Lopez"),
            new Email("martin.lopez@example.com"), 
            new PhoneNumber("600000000"), 
            new Address(Province.BARCELONA, "BCN", "08001", "Calle Falsa", "1", 1, "A"),
            new Password("Autoseller123!"),
            Status.ACTIVE
        );
    }
}
