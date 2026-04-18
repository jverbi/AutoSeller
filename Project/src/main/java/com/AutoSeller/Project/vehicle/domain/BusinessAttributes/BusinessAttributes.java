package com.AutoSeller.Project.vehicle.domain.BusinessAttributes;

import java.util.UUID;

public record BusinessAttributes(
    UUID sellerId,
    PublicationDate date,
    AdStatusEnum status
) {
    
}
