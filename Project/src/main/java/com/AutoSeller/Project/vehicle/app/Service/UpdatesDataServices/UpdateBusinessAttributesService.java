package com.AutoSeller.Project.vehicle.app.Service.UpdatesDataServices;

import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.BusinessAttributes;
import com.AutoSeller.Project.vehicle.app.Dto.BusinessAttributesDto.BusinessAttributesDto;
import com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase.UpdateBusinessAttributesUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;

@Service
public class UpdateBusinessAttributesService implements UpdateBusinessAttributesUseCase {

    private final VehicleRepositoryPort repository;

    public UpdateBusinessAttributesService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void updateBusinessAttributes(UUID id, BusinessAttributesDto bussinesDto) {

     
        Vehicle vehicle = repository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Vehicle not found with id: " + id));

        BusinessAttributes current = vehicle.getBusinessAttributes();

      
        BusinessAttributes updated = new BusinessAttributes(
                (bussinesDto.sellerId() != null && !bussinesDto.sellerId().isBlank()) 
                    ? UUID.fromString(bussinesDto.sellerId()) 
                    : current.sellerId(), 
                
                
                current.date(),
                current.status()
        );

        
        vehicle.updateBusinessData(updated);
        repository.saveVehicle(vehicle);
    }
}