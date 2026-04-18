package com.AutoSeller.Project.vehicle.domain.Location;

import com.AutoSeller.Project.user.valueObject.Address.Province;

public record Location(
    Province province,
    String city,
    String zipCode
) {
    
}
