package com.AutoSeller.Project.vehicle.domain.VehicleInfo;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record VehicleInfo(
        BrandEnum brand,
        Model model,
        YearOfManufacture yearManufacture,
        Price price,
        BodyTypeEnum bodyType,
        LicensePlate licensePlate
) {
    public VehicleInfo {
        if (brand == null) throw new ValidationObjectException("Brand cannot be null");
        if (model == null) throw new ValidationObjectException("Model cannot be null");
        if (yearManufacture == null) throw new ValidationObjectException("Year cannot be null");
        if (price == null) throw new ValidationObjectException("Price cannot be null");
        if (bodyType == null) throw new ValidationObjectException("Body type cannot be null");
        if (licensePlate == null) throw new ValidationObjectException("License plate cannot be null");
    }
}
