package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;

import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort; 
import com.AutoSeller.Project.vehicle.domain.Location.*;
import com.AutoSeller.Project.vehicle.app.Dto.LocationDto.LocationDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateLocationUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;

@Service
public class UpdateLocationService implements UpdateLocationUseCase {

    private final VehicleRepositoryPort repository;

    public UpdateLocationService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void updateLocation(UUID id, LocationDto locationDto) {

        
        Vehicle vehicle = repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));

    
        Location current = vehicle.getLocation();

        
        Location updated = new Location(
                
                locationDto.province() != null ? locationDto.province() : current.province(),
                    
                
                (locationDto.city() != null && !locationDto.city().isBlank()) 
                    ? locationDto.city() 
                    : current.city(),

                (locationDto.zipCode() != null && !locationDto.zipCode().isBlank()) 
                    ? locationDto.zipCode() 
                    : current.zipCode()
        );

    
        vehicle.updateLocation(updated);
        repository.saveVehicle(vehicle);
    }
}
