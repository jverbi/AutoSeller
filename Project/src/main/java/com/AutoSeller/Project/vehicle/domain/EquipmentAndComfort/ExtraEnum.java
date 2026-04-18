package com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort;

public enum ExtraEnum {
    
    SUNROOF("Techo solar"),
    GPS_NAVIGATION("Navegador GPS"),
    CAMERA_360("Cámara 360°"),
    HEATED_SEATS("Asientos calefactables"),
    APPLE_CARPLAY_ANDROID_AUTO("Apple CarPlay / Android Auto");

    private final String label;

    ExtraEnum(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
