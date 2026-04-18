package com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort;

import java.util.Set;

import com.AutoSeller.Project.Exception.ValidationObjectException;


public record EquipmentComfort(
    String color,
    UpholsteryEnum upholstery, //TApiceria
    DoorNumberEnum door,
    NumberPlacesEnum places,
    Set<ExtraEnum> extra
) {
    public EquipmentComfort{
        if(color == null) throw new ValidationObjectException("Color can not be blank or null");
    }
}
