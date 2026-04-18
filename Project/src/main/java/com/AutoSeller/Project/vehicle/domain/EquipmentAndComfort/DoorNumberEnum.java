package com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort;

public enum DoorNumberEnum {
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    EIGHT(8),
    TEN(10),
    TWELVE(12);

    private final int value;

    DoorNumberEnum(int value) {
        this.value = value;
    }

    public int value() {
        return value;
    }
}
