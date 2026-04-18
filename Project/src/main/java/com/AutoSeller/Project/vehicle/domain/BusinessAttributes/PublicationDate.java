package com.AutoSeller.Project.vehicle.domain.BusinessAttributes;

import java.time.LocalDateTime;

public record PublicationDate(LocalDateTime value) {

    public PublicationDate {
        if (value == null) {
            throw new IllegalArgumentException("Publication date cannot be null");
        }
    }

    public static PublicationDate now() {
        return new PublicationDate(LocalDateTime.now());
    }
}
