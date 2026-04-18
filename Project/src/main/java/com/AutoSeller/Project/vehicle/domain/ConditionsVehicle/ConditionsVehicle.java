package com.AutoSeller.Project.vehicle.domain.ConditionsVehicle;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record ConditionsVehicle(
    ConditionEnum condition,
    OwnerNumberEnum ownerNumber,
    MaintenanceBookEnum maintenanceBook,
    LastITV lastITV,
    EnvironmentalLabelEnum environmentalLabel
) {

    public ConditionsVehicle{
        if (condition == null) throw new ValidationObjectException("Condition cannot be null");
        if (ownerNumber == null) throw new ValidationObjectException("Owner Number cannot be null");
        if (maintenanceBook == null) throw new ValidationObjectException("Maintenance Book cannot be null");
        if (lastITV == null) throw new ValidationObjectException("Last ITV cannot be null");
        if (environmentalLabel == null) throw new ValidationObjectException("Environmental type cannot be null");
    }
    
}
