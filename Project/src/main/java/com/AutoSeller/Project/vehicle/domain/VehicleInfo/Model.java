package com.AutoSeller.Project.vehicle.domain.VehicleInfo;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Model(String model) {
    
    public Model {
        if (model == null || model.isBlank()) {
            throw new ValidationObjectException("Model cannot be null or blank");
        }
        model = model.toUpperCase().trim();
    }
    
}
