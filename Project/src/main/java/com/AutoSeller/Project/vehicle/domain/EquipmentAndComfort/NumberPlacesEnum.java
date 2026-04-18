package com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort;

public enum NumberPlacesEnum {
    TWO(2),
    FOUR(4),
    FIVE(5),
    SEVEN(7);

    private final int value;

    NumberPlacesEnum(int value) {
        this.value = value;
    }

    public int value() {
        return value;
    }
}
