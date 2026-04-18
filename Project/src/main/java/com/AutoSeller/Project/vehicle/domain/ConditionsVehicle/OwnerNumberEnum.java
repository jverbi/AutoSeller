package com.AutoSeller.Project.vehicle.domain.ConditionsVehicle;

public enum OwnerNumberEnum {
    FIRST_OWNER("First Owner"),
    SECOND_OWNER("Second Owner"),
    THIRD_OWNER("Third Owner"),
    MULTIPLE_OWNERS("Multiple Owners");

    private final String displayName;

    OwnerNumberEnum(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}