package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.TechnicalSpecification.TechnicalSpecificationDto;

public interface UpdateSpecificationsUseCase {
    void updateSpecifications(UUID id,TechnicalSpecificationDto specificationDto);
}
