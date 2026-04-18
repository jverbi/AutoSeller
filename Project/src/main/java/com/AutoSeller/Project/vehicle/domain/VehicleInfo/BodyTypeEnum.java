package com.AutoSeller.Project.vehicle.domain.VehicleInfo;

public enum BodyTypeEnum {
    SEDAN("Sedán", "sed"),
    COMPACT("Compacto", "hatch"),
    SUV("SUV / Crossover", "suv"),
    COUPE("Coupé", "cou"),
    CABRIO("Descapotable", "cab"),
    WAGON("Familiar / Ranchera", "wag"),
    MPV("Monovolumen", "mpv"),
    PICKUP("Pick-up", "pck"),
    VAN("Furgoneta / Comercial", "van");

    private final String displayName;
    private final String slug;

    BodyTypeEnum(String displayName, String slug) {
        this.displayName = displayName;
        this.slug = slug;
    }

    public String getDisplayName() { return displayName; }
    public String getSlug() { return slug; }

    // Método de utilidad para buscar por el código de la URL
    public static BodyTypeEnum fromSlug(String slug) {
        for (BodyTypeEnum type : values()) {
            if (type.slug.equalsIgnoreCase(slug)) return type;
        }
        throw new IllegalArgumentException("Unknown body type: " + slug);
    }
}
