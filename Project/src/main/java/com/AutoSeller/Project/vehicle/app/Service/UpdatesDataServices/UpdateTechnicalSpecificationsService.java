package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.app.Dto.TechnicalSpecification.TechnicalSpecificationDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateSpecificationsUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.EngineDisplacement;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Mileage;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Power;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TechnicalSpecifications;

@Service
public class UpdateTechnicalSpecificationsService implements UpdateSpecificationsUseCase{
    private final VehicleRepositoryPort vehicleRepository;

    public UpdateTechnicalSpecificationsService(VehicleRepositoryPort vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    @Transactional
    public void updateSpecifications(UUID id, TechnicalSpecificationDto specificationDto) {

        Vehicle vehicle = vehicleRepository.findById(id)
                           .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));

        TechnicalSpecifications current = vehicle.getSpecification();
        
        TechnicalSpecifications updated = new TechnicalSpecifications(
            
            specificationDto.mileage() != 0 
                ? new Mileage(specificationDto.mileage()) 
                : current.mileage(),

            
            specificationDto.fuelType() != null 
                ? specificationDto.fuelType() 
                : current.fuelType(),

            specificationDto.transmission() != null 
                ? specificationDto.transmission() 
                : current.transmission(),

           
            specificationDto.power() != 0 
                ? new Power(specificationDto.power(), 0.0) 
                : current.power(),

           
            specificationDto.displacement() != 0 
                ? new EngineDisplacement(specificationDto.displacement(), 0.0) 
                : current.displacement(),

            specificationDto.traction() != null 
                ? specificationDto.traction() 
                : current.traction(),

            specificationDto.motorType() != null 
                ? specificationDto.motorType() 
                : current.motorType()
        );

        vehicle.upTechnicalSpecifications(updated);
        vehicleRepository.saveVehicle(vehicle);
    }
}
